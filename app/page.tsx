"use client"

import Hero from "@/components/hero"
import BestSellers from "@/components/best-sellers"

export default function Home() {
  return (
    <main className="min-h-screen bg-background">
      <Hero />
      <BestSellers />
    </main>
  )
}
