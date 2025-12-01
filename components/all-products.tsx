"use client"

import { useState, useEffect } from "react"
import ProductCard from "./product-card"
import { fetchProducts } from "@/lib/api"

export default function AllProducts({ onAddToCart, favorites, onToggleFavorite }: any) {
  const [products, setProducts] = useState<any[]>([])
  const [sortBy, setSortBy] = useState("featured")
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    async function loadProducts() {
      setLoading(true)
      const allProducts = await fetchProducts()
      setProducts(allProducts)
      setLoading(false)
    }
    loadProducts()
  }, [])

  const displayProducts = products.map((product) => ({
    id: product.id.toString(),
    name: product.name,
    brand: product.brand,
    price: product.variants?.[0]?.price || 0,
    image: `/placeholder.svg?height=300&width=300&query=${encodeURIComponent(product.brand + " " + product.name + " perfume")}`,
    description: product.description,
    rating: 4.5,
    reviews: 128,
  }))

  const sortedProducts = [...displayProducts].sort((a, b) => {
    if (sortBy === "price-low") return a.price - b.price
    if (sortBy === "price-high") return b.price - a.price
    if (sortBy === "rating") return b.rating - a.rating
    return 0
  })

  if (loading) {
    return (
      <section className="py-20 bg-white">
        <div className="max-w-7xl mx-auto px-4">
          <p className="text-center text-muted-foreground">Loading fragrances...</p>
        </div>
      </section>
    )
  }

  return (
    <section className="py-20 bg-white">
      <div className="max-w-7xl mx-auto px-4">
        <div className="mb-12">
          <h2 className="text-4xl font-serif font-bold text-foreground mb-4">All Fragrances</h2>

          <div className="flex items-center justify-between mb-8">
            <p className="text-muted-foreground">Showing {sortedProducts.length} fragrances</p>
            <select
              value={sortBy}
              onChange={(e) => setSortBy(e.target.value)}
              className="px-4 py-2 border border-border rounded-lg text-foreground bg-background"
            >
              <option value="featured">Featured</option>
              <option value="price-low">Price: Low to High</option>
              <option value="price-high">Price: High to Low</option>
              <option value="rating">Highest Rated</option>
            </select>
          </div>
        </div>

        <div className="grid md:grid-cols-2 lg:grid-cols-4 gap-6">
          {sortedProducts.map((product) => (
            <ProductCard
              key={product.id}
              product={product}
              isFavorite={favorites.includes(product.id)}
              onToggleFavorite={() => onToggleFavorite(product.id)}
              onAddToCart={() => onAddToCart(product)}
            />
          ))}
        </div>
      </div>
    </section>
  )
}
