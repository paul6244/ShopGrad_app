import type { Metadata } from "next";

export const metadata: Metadata = {
  title: "ShopGrad API",
  description: "Backend API for the ShopGrad Android app",
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
