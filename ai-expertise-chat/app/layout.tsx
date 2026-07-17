import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "Nordic Real Estate AI",
  description: "AI Estate Expert",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en" className="h-full">
      <body className="bg-surface-container text-on-surface font-body-md h-full">
        {children}
      </body>
    </html>
  );
}