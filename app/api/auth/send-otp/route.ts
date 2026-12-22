import { NextRequest, NextResponse } from "next/server";
import { ensureSchema, pool } from "@/lib/db";
import {
  OTP_RESEND_COOLDOWN_MS,
  OTP_TTL_MS,
  generateOtpCode,
  hashOtpCode,
  normalizeGhanaPhone,
} from "@/lib/otp";

export const runtime = "nodejs";
export const dynamic = "force-dynamic";

const ARKESEL_ENDPOINT = "https://sms.arkesel.com/api/v2/sms/send";
const ARKESEL_SENDER_ID = process.env.ARKESEL_SENDER_ID || "ShopGrad";

async function sendSms(phone: string, message: string): Promise<boolean> {
  const apiKey = process.env.ARKESEL_API_KEY;
  if (!apiKey) return false;
  try {
    const res = await fetch(ARKESEL_ENDPOINT, {
      method: "POST",
      headers: {
        "api-key": apiKey,
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        sender: ARKESEL_SENDER_ID,
        message,
        recipients: [phone],
      }),
    });
    const data = await res.json().catch(() => null);
    if (!res.ok || data?.status !== "success") {
      console.error("Arkesel send failed:", res.status, JSON.stringify(data));
    }
    return res.ok && data?.status === "success";
  } catch (e) {
    console.error("Arkesel send error:", e);
    return false;
  }
}

export async function POST(req: NextRequest) {
  try {
    const body = await req.json().catch(() => null);
    const phone = normalizeGhanaPhone(String(body?.phone ?? ""));
    if (!phone) {
      return NextResponse.json(
        { status: "error", message: "Invalid Ghana phone number" },
        { status: 422 }
      );
    }

    await ensureSchema();

    const registered = await pool.query(`SELECT id FROM users WHERE phone = $1 LIMIT 1`, [phone]);
    if (registered.rows.length === 0) {
      return NextResponse.json(
        { status: "error", code: "not_registered", message: "No account found for this number. Sign up first." },
        { status: 403 }
      );
    }

    // Resend cooldown: reject if a code was created in the last 30s
    const recent = await pool.query(
      `SELECT created_at FROM otp_codes
       WHERE phone = $1 AND consumed = false
       ORDER BY created_at DESC LIMIT 1`,
      [phone]
    );
    if (recent.rows.length > 0) {
      const waitMs = OTP_RESEND_COOLDOWN_MS - (Date.now() - new Date(recent.rows[0].created_at).getTime());
      if (waitMs > 0) {
        return NextResponse.json(
          { status: "error", message: "Please wait before requesting a new code", retry_after_seconds: Math.ceil(waitMs / 1000) },
          { status: 429 }
        );
      }
    }

    const code = generateOtpCode();

    // Invalidate previous codes and store the new one (hashed)
    await pool.query(`UPDATE otp_codes SET consumed = true WHERE phone = $1 AND consumed = false`, [phone]);
    await pool.query(
      `INSERT INTO otp_codes (phone, code_hash, expires_at) VALUES ($1, $2, $3)`,
      [phone, hashOtpCode(code), new Date(Date.now() + OTP_TTL_MS).toISOString()]
    );

    const sent = await sendSms(
      phone,
      `Your ShopGrad verification code is ${code}. Valid for 5 minutes. Do not share this code.`
    );

    if (!sent) {
      return NextResponse.json(
        { status: "error", message: "Failed to send SMS. Please try again." },
        { status: 502 }
      );
    }

    return NextResponse.json({
      status: "success",
      phone,
      expires_in_seconds: Math.floor(OTP_TTL_MS / 1000),
    });
  } catch (err) {
    console.error("send-otp error", err);
    return NextResponse.json(
      { status: "error", message: "Internal server error" },
      { status: 500 }
    );
  }
}
