"use client"

import { useState } from "react"
import { usePathname } from "next/navigation"
import Header from "@/components/header"
import Cart from "@/components/cart"
import Footer from "@/components/footer"

export default function ClientLayout({ children }: { children: React.ReactNode }) {
  const [cartOpen, setCartOpen] = useState(false)
  const pathname = usePathname()
  
  // Don't show client header/footer on admin routes or auth pages
  const isAdminRoute = pathname?.startsWith("/admin")
  const isAuthRoute = pathname?.startsWith("/auth")

  if (isAdminRoute || isAuthRoute) {
    return <>{children}</>
  }

  return (
    <>
      <Header cartOpen={cartOpen} setCartOpen={setCartOpen} cartCount={0} />
      {cartOpen && <Cart setCartOpen={setCartOpen} />}
      {children}
      <Footer />
    </>
  )
}
