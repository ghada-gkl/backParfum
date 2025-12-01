"use client"

import { useEffect, useState } from "react"
import { useSearchParams } from "next/navigation"
import { fetchProducts, fetchCategories, searchProducts, fetchProductsByCategory } from "@/lib/api"
import ProductCard from "@/components/product-card"
import { Input } from "@/components/ui/input"
import { Button } from "@/components/ui/button"
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select"
import { Search } from "lucide-react"

export default function ProductsPage() {
  const searchParams = useSearchParams()
  const [products, setProducts] = useState<any[]>([])
  const [filteredProducts, setFilteredProducts] = useState<any[]>([])
  const [categories, setCategories] = useState<any[]>([])
  const [isLoading, setIsLoading] = useState(true)
  const [searchQuery, setSearchQuery] = useState("")
  const [selectedCategory, setSelectedCategory] = useState<string>("all")
  const [selectedGender, setSelectedGender] = useState<string>("all")
  const [sortBy, setSortBy] = useState<string>("featured")
  const [priceRange, setPriceRange] = useState<[number, number]>([0, 1000])

  useEffect(() => {
    loadCategories()
    
    // Check for search param from header
    const searchParam = searchParams.get('search')
    if (searchParam) {
      setSearchQuery(searchParam)
      handleSearchWithQuery(searchParam)
    } else {
      loadProducts()
    }
  }, [searchParams])

  const loadCategories = async () => {
    try {
      const data = await fetchCategories()
      setCategories(data)
    } catch (error) {
      console.error("Failed to load categories:", error)
    }
  }

  const loadProducts = async () => {
    try {
      setIsLoading(true)
      const data = await fetchProducts()
      console.log('Loaded products:', data)
      console.log('First product:', data[0])
      setProducts(data)
      setFilteredProducts(data)
    } catch (error) {
      console.error("Failed to load products:", error)
    } finally {
      setIsLoading(false)
    }
  }

  // Apply all filters
  useEffect(() => {
    console.log('Applying filters - products:', products.length, 'selectedGender:', selectedGender, 'sortBy:', sortBy)
    let result = [...products]

    // Gender filter
    if (selectedGender !== "all") {
      result = result.filter(p => {
        const productGender = p.gender?.toUpperCase()
        const filterGender = selectedGender.toUpperCase()
        console.log('Comparing:', productGender, '===', filterGender)
        return productGender === filterGender
      })
      console.log('After gender filter:', result.length)
    }

    // Price range filter
    result = result.filter(p => {
      const price = p.variants?.[0]?.price || 0
      return price >= priceRange[0] && price <= priceRange[1]
    })

    // Sort
    if (sortBy === "price-asc") {
      result.sort((a, b) => {
        const priceA = a.variants?.[0]?.price || 0
        const priceB = b.variants?.[0]?.price || 0
        return priceA - priceB
      })
    } else if (sortBy === "price-desc") {
      result.sort((a, b) => {
        const priceA = a.variants?.[0]?.price || 0
        const priceB = b.variants?.[0]?.price || 0
        return priceB - priceA
      })
    } else if (sortBy === "name") {
      result.sort((a, b) => (a.name || '').localeCompare(b.name || ''))
    } else if (sortBy === "newest") {
      result.sort((a, b) => {
        const dateA = new Date(b.createdAt || 0).getTime()
        const dateB = new Date(a.createdAt || 0).getTime()
        return dateA - dateB
      })
    }

    console.log('Final filtered products:', result.length)
    setFilteredProducts(result)
  }, [products, selectedGender, priceRange, sortBy])

  const handleSearch = async () => {
    if (!searchQuery.trim()) {
      loadProducts()
      return
    }
    
    await handleSearchWithQuery(searchQuery)
  }

  const handleSearchWithQuery = async (query: string) => {
    try {
      setIsLoading(true)
      const data = await searchProducts(query)
      setProducts(data)
      setFilteredProducts(data)
    } catch (error) {
      console.error("Failed to search products:", error)
    } finally {
      setIsLoading(false)
    }
  }

  const handleCategoryChange = async (value: string) => {
    setSelectedCategory(value)
    
    if (value === "all") {
      loadProducts()
      return
    }
    
    try {
      setIsLoading(true)
      const data = await fetchProductsByCategory(parseInt(value))
      setProducts(data)
      setFilteredProducts(data)
    } catch (error) {
      console.error("Failed to filter by category:", error)
    } finally {
      setIsLoading(false)
    }
  }

  const handleGenderFilter = (gender: string) => {
    setSelectedGender(gender)
  }

  return (
    <div className="min-h-screen bg-background">
      <main className="container mx-auto px-4 py-8">
        <h1 className="text-4xl font-bold font-serif mb-8">Tous les Parfums</h1>
        
        {/* Filters */}
        <div className="mb-8 space-y-4">
          <div className="flex flex-col md:flex-row gap-4">
            {/* Search */}
            <div className="flex-1 flex gap-2">
              <Input
                type="search"
                placeholder="Rechercher un parfum..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                onKeyPress={(e) => e.key === 'Enter' && handleSearch()}
                className="flex-1"
              />
              <Button onClick={handleSearch}>
                <Search className="h-4 w-4 mr-2" />
                Rechercher
              </Button>
            </div>
          </div>

          <div className="flex flex-col md:flex-row gap-4">
            {/* Category Filter */}
            <Select value={selectedCategory} onValueChange={handleCategoryChange}>
              <SelectTrigger className="w-full md:w-48">
                <SelectValue placeholder="Category" />
              </SelectTrigger>
              <SelectContent>
                <SelectItem value="all">All Categories</SelectItem>
                {categories.map((category) => (
                  <SelectItem key={category.id} value={category.id.toString()}>
                    {category.name}
                  </SelectItem>
                ))}
              </SelectContent>
            </Select>

            {/* Sort */}
            <Select value={sortBy} onValueChange={setSortBy}>
              <SelectTrigger className="w-full md:w-48">
                <SelectValue placeholder="Sort by" />
              </SelectTrigger>
              <SelectContent>
                <SelectItem value="featured">Featured</SelectItem>
                <SelectItem value="price-asc">Price: Low to High</SelectItem>
                <SelectItem value="price-desc">Price: High to Low</SelectItem>
                <SelectItem value="name">Name A-Z</SelectItem>
                <SelectItem value="newest">Newest First</SelectItem>
              </SelectContent>
            </Select>

            {/* Gender Filter */}
            <div className="flex gap-2 flex-wrap">
              <Button 
                size="sm"
                variant={selectedGender === "all" ? "default" : "outline"}
                onClick={() => handleGenderFilter("all")}
              >
                All
              </Button>
              <Button 
                size="sm"
                variant={selectedGender === "WOMEN" ? "default" : "outline"}
                onClick={() => handleGenderFilter("WOMEN")}
              >
                Women
              </Button>
              <Button 
                size="sm"
                variant={selectedGender === "MEN" ? "default" : "outline"}
                onClick={() => handleGenderFilter("MEN")}
              >
                Men
              </Button>
              <Button 
                size="sm"
                variant={selectedGender === "UNISEX" ? "default" : "outline"}
                onClick={() => handleGenderFilter("UNISEX")}
              >
                Unisex
              </Button>
            </div>
          </div>

          {/* Results count */}
          <div className="text-sm text-muted-foreground">
            Showing {filteredProducts.length} of {products.length} products
          </div>
        </div>
        
        {isLoading ? (
          <div className="text-center py-12">Loading...</div>
        ) : filteredProducts.length === 0 ? (
          <div className="text-center py-12 text-muted-foreground">
            No products found
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
            {filteredProducts.map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        )}
      </main>
    </div>
  )
}
