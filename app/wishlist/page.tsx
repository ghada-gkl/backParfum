"use client"

import { useEffect } from "react"
import { useAuth } from "@/contexts/AuthContext"
import { useRouter } from "next/navigation"
import Link from "next/link"
import { Card, CardContent } from "@/components/ui/card"
import { Button } from "@/components/ui/button"
import { useWishlist } from "@/hooks/use-wishlist"
import { useCart } from "@/contexts/CartContext"
import { Heart, ShoppingBag, Trash2 } from "lucide-react"
import { useToast } from "@/hooks/use-toast"

export default function WishlistPage() {
  const { user, isAuthenticated } = useAuth()
  const router = useRouter()
  const { wishlistItems, toggleWishlist, isLoading } = useWishlist()
  const { addItem } = useCart()
  const { toast } = useToast()

  useEffect(() => {
    if (!isAuthenticated) {
      router.push("/auth/login?redirect=/wishlist")
    }
  }, [isAuthenticated, router])

  const handleAddToCart = async (product: any) => {
    if (!isAuthenticated || !user) {
      toast({
        title: "Tu dois être connecté",
        description: "Connecte-toi pour ajouter des articles au panier",
      })
      return
    }

    if (!product.variants || product.variants.length === 0) {
      toast({
        title: "Error",
        description: "Product has no available variants",
        variant: "destructive",
      })
      return
    }

    try {
      const firstVariant = product.variants[0]
      await addItem(firstVariant.id, 1)
      toast({
        title: "Added to cart",
        description: `${product.name} has been added to your cart`,
      })
    } catch (error) {
      toast({
        title: "Error",
        description: "Failed to add item to cart",
        variant: "destructive",
      })
    }
  }

  const handleRemoveFromWishlist = async (productId: number) => {
    if (!user) return
    try {
      await toggleWishlist(productId)
      toast({
        title: "Removed from wishlist",
        description: "Product has been removed from your wishlist",
      })
    } catch (error) {
      toast({
        title: "Error",
        description: "Failed to remove from wishlist",
        variant: "destructive",
      })
    }
  }

  if (!isAuthenticated || !user) {
    return null
  }

  return (
    <div className="min-h-screen bg-background">
      <main className="container mx-auto px-4 py-8">
        <h1 className="text-3xl font-bold mb-8">My Wishlist</h1>

        {isLoading ? (
          <div className="text-center py-12">Loading...</div>
        ) : wishlistItems.length === 0 ? (
          <Card>
            <CardContent className="py-12 text-center">
              <Heart className="mx-auto h-12 w-12 text-muted-foreground mb-4" />
              <p className="text-xl text-muted-foreground mb-4">Your wishlist is empty</p>
              <Link href="/products">
                <Button>Browse Products</Button>
              </Link>
            </CardContent>
          </Card>
        ) : (
          <div className="grid md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
            {wishlistItems.map((item) => {
              const product = item.product
              return (
                <Card key={item.id} className="group overflow-hidden">
                  <CardContent className="p-0">
                    <Link href={`/products/${product.id}`}>
                      <div className="relative aspect-square overflow-hidden bg-gradient-to-br from-pink-100 to-purple-100">
                        {product.imageUrl ? (
                          <img
                            src={product.imageUrl}
                            alt={product.name}
                            className="object-cover w-full h-full group-hover:scale-105 transition-transform duration-300"
                          />
                        ) : (
                          <div className="flex items-center justify-center h-full text-6xl">
                            🧴
                          </div>
                        )}
                      </div>
                    </Link>
                    <div className="p-4">
                      <p className="text-sm text-muted-foreground">{product.brand}</p>
                      <h3 className="font-semibold text-lg mb-2">{product.name}</h3>
                      <p className="text-sm text-muted-foreground mb-2">
                        {product.gender}
                      </p>
                      {product.variants && product.variants.length > 0 && (
                        <p className="text-xl font-bold mb-4">
                          ${product.variants[0].price}
                        </p>
                      )}
                      <div className="flex gap-2">
                        <Button
                          size="sm"
                          className="flex-1"
                          onClick={() => handleAddToCart(product)}
                        >
                          <ShoppingBag className="mr-2 h-4 w-4" />
                          Add to Cart
                        </Button>
                        <Button
                          size="sm"
                          variant="outline"
                          onClick={() => handleRemoveFromWishlist(product.id)}
                        >
                          <Trash2 className="h-4 w-4" />
                        </Button>
                      </div>
                    </div>
                  </CardContent>
                </Card>
              )
            })}
          </div>
        )}
      </main>
    </div>
  )
}
