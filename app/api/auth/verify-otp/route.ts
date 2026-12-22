import { NextRequest, NextResponse } from "next/server";
import { ensureSchema, pool } from "@/lib/db";
import {
  OTP_MAX_ATTEMPTS,
  codesMatch,
  normalizeGhanaPhone,
} from "@/lib/otp";

export const runtime = "nodejs";
export const dynamic = "force-dynamic";

export async function POST(req: NextRequest) {
  try {
    const body = await req.json().catch(() => null);
    const phone = normalizeGhanaPhone(String(body?.phone ?? ""));
    const code = String(body?.code ?? "").trim();

    if (!phone || !/^\d{6}$/.test(code)) {
      return NextResponse.json(
        { status: "error", message: "Invalid phone or code" },
        { status: 422 }
      );
    }

    await ensureSchema();

    const result = await pool.query(
      `SELECT id, code_hash, expires_at, attempts
       FROM otp_codes
       WHERE phone = $1 AND consumed = false
       ORDER BY created_at DESC LIMIT 1`,
      [phone]
    );

    if (result.rows.length === 0) {
      return NextResponse.json(
        { status: "error", code: "no_session", message: "No pending verification. Request a new code." },
        { status: 400 }
      );
    }

    const otp = result.rows[0];

    if (new Date(otp.expires_at).getTime() < Date.now()) {
      await pool.query(`UPDATE otp_codes SET consumed = true WHERE id = $1`, [otp.id]);
      return NextResponse.json(
        { status: "error", code: "expired", message: "Code expired. Request a new one." },
        { status: 400 }
      );
    }

    if (otp.attempts >= OTP_MAX_ATTEMPTS) {
      await pool.query(`UPDATE otp_codes SET consumed = true WHERE id = $1`, [otp.id]);
      return NextResponse.json(
        { status: "error", code: "locked", message: "Too many attempts. Request a new code." },
        { status: 429 }
      );
    }

    if (!codesMatch(code, otp.code_hash)) {
      const attempts = otp.attempts + 1;
      await pool.query(`UPDATE otp_codes SET attempts = $1 WHERE id = $2`, [attempts, otp.id]);
      const remaining = OTP_MAX_ATTEMPTS - attempts;
      return NextResponse.json(
        {
          status: "error",
          code: remaining <= 0 ? "locked" : "wrong_code",
          message: remaining <= 0 ? "Too many attempts. Request a new code." : "Incorrect code.",
          attempts_remaining: Math.max(remaining, 0),
        },
        { status: 400 }
      );
    }

    // Correct code — consume it and return the registered user
    await pool.query(`UPDATE otp_codes SET consumed = true WHERE id = $1`, [otp.id]);

    const user = await pool.query(
      `UPDATE users SET last_login_at = now() WHERE phone = $1
       RETURNING id, phone, name, email, created_at`,
      [phone]
    );

    if (user.rows.length === 0) {
      return NextResponse.json(
        { status: "error", code: "not_registered", message: "No account found for this number. Sign up first." },
        { status: 403 }
      );
    }

    return NextResponse.json({ status: "success", user: user.rows[0] });
  } catch (err) {
    console.error("verify-otp error", err);
    return NextResponse.json(
      { status: "error", message: "Internal server error" },
      { status: 500 }
    );
  }
}
