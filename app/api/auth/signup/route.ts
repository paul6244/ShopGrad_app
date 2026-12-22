import { randomUUID } from "crypto";
import { NextRequest, NextResponse } from "next/server";
import { ensureSchema, pool } from "@/lib/db";
import { normalizeGhanaPhone } from "@/lib/otp";
import { hashPassword } from "@/lib/password";

export const runtime = "nodejs";
export const dynamic = "force-dynamic";

const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export async function POST(req: NextRequest) {
  try {
    const body = await req.json().catch(() => null);
    const name = String(body?.name ?? "").trim();
    const email = String(body?.email ?? "").trim().toLowerCase();
    const password = String(body?.password ?? "");
    const phone = normalizeGhanaPhone(String(body?.phone ?? ""));

    if (!name || !EMAIL_RE.test(email) || password.length < 8 || !phone) {
      return NextResponse.json(
        { status: "error", message: "Invalid name, email, password (min 8 chars), or phone number" },
        { status: 422 }
      );
    }

    await ensureSchema();

    const existing = await pool.query(
      `SELECT id FROM users WHERE phone = $1 OR lower(email) = $2 LIMIT 1`,
      [phone, email]
    );
    if (existing.rows.length > 0) {
      return NextResponse.json(
        { status: "error", code: "already_registered", message: "An account with this phone or email already exists" },
        { status: 409 }
      );
    }

    const user = await pool.query(
      `INSERT INTO users (id, phone, name, email, password_hash)
       VALUES ($1, $2, $3, $4, $5)
       RETURNING id, phone, name, email, created_at`,
      [`usr_${randomUUID()}`, phone, name, email, hashPassword(password)]
    );

    return NextResponse.json({ status: "success", user: user.rows[0] });
  } catch (err) {
    console.error("signup error", err);
    return NextResponse.json(
      { status: "error", message: "Internal server error" },
      { status: 500 }
    );
  }
}
