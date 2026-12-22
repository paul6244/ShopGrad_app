import { NextRequest, NextResponse } from "next/server";
import { ensureSchema, pool } from "@/lib/db";
import { verifyPassword } from "@/lib/password";

export const runtime = "nodejs";
export const dynamic = "force-dynamic";

export async function POST(req: NextRequest) {
  try {
    const body = await req.json().catch(() => null);
    const email = String(body?.email ?? "").trim().toLowerCase();
    const password = String(body?.password ?? "");

    if (!email || !password) {
      return NextResponse.json(
        { status: "error", message: "Email and password are required" },
        { status: 422 }
      );
    }

    await ensureSchema();

    const result = await pool.query(
      `SELECT id, phone, name, email, password_hash FROM users WHERE lower(email) = $1 LIMIT 1`,
      [email]
    );

    const user = result.rows[0];
    if (!user || !user.password_hash || !verifyPassword(password, user.password_hash)) {
      return NextResponse.json(
        { status: "error", code: "invalid_credentials", message: "Incorrect email or password" },
        { status: 401 }
      );
    }

    await pool.query(`UPDATE users SET last_login_at = now() WHERE id = $1`, [user.id]);

    return NextResponse.json({
      status: "success",
      user: { id: user.id, phone: user.phone, name: user.name, email: user.email },
    });
  } catch (err) {
    console.error("signin error", err);
    return NextResponse.json(
      { status: "error", message: "Internal server error" },
      { status: 500 }
    );
  }
}
