"use client"

import { useEffect, useState } from "react"
import { useParams } from "next/navigation"
import { fetchProductById, fetchProductReviews, formatPrice, createReview } from "@/lib/api"
import { useCart } from "@/contexts/CartContext"
import { useWishlist } from "@/hooks/use-wishlist"
import { useAuth } from "@/contexts/AuthContext"
import { Button } from "@/components/ui/button"
import { Badge } from "@/components/ui/badge"
import { Card, CardContent } from "@/components/ui/card"
import { Textarea } from "@/components/ui/textarea"
import { Heart, ShoppingCart, Star } from "lucide-react"
import { useToast } from "@/hooks/use-toast"

export default function ProductPage() {
  const params = useParams()
  const [product, setProduct] = useState<any>(null)
  const [reviews, setReviews] = useState<any[]>([])
  const [selectedVariant, setSelectedVariant] = useState<any>(null)
  const [quantity, setQuantity] = useState(1)
  const [rating, setRating] = useState(0)
  const [comment, setComment] = useState("")
  const [submittingReview, setSubmittingReview] = useState(false)
  const { addItem } = useCart()
  const { isInWishlist, toggleWishlist } = useWishlist()
  const { user, isAuthenticated } = useAuth()
  const { toast } = useToast()

  useEffect(() => {
    const loadProduct = async () => {
      try {
        const data = await fetchProductById(params.id as string)
        setProduct(data)
        if (data.variants && data.variants.length > 0) {
          setSelectedVariant(data.variants[0])
        }
      } catch (error) {
        console.error("Failed to load product:", error)
      }
    }

    const loadReviews = async () => {
      try {
        const data = await fetchProductReviews(Number(params.id))
        setReviews(data)
      } catch (error) {
        console.error("Failed to load reviews:", error)
      }
    }

    loadProduct()
    loadReviews()
  }, [params.id])

  const handleAddToCart = async () => {
    if (!isAuthenticated || !user) {
      toast({
        title: "Tu dois être connecté",
        description: "Connecte-toi pour ajouter des articles au panier",
      })
      return
    }

    if (!selectedVariant) {
      toast({
        title: "Sélectionnez une taille",
        variant: "destructive",
      })
      return
    }

    try {
      await addItem(selectedVariant.id, quantity)
      toast({
        title: "Ajouté au panier",
        description: `${product.name} a été ajouté à votre panier`,
      })
    } catch (error) {
      toast({
        title: "Erreur",
        description: "Impossible d'ajouter au panier",
        variant: "destructive",
      })
    }
  }

  const handleToggleWishlist = async () => {
    try {
      await toggleWishlist(product.id)
      toast({
        title: isInWishlist(product.id) ? "Removed from wishlist" : "Added to wishlist",
      })
    } catch (error) {
      toast({
        title: "Error",
        description: "You must be logged in",
        variant: "destructive",
      })
    }
  }

  const handleSubmitReview = async (e: React.FormEvent) => {
    e.preventDefault()
    
    if (!isAuthenticated || !user) {
      toast({
        title: "Error",
        description: "You must be logged in to leave a review",
        variant: "destructive",
      })
      return
    }

    if (rating === 0 || !comment.trim()) {
      toast({
        title: "Error",
        description: "Please provide a rating and comment",
        variant: "destructive",
      })
      return
    }

    try {
      setSubmittingReview(true)
      await createReview(product.id, user.id, rating, comment)
      
      // Reload reviews
      const updatedReviews = await fetchProductReviews(Number(params.id))
      setReviews(updatedReviews)
      
      // Reset form
      setRating(0)
      setComment("")
      
      toast({
        title: "Review submitted",
        description: "Thank you for your feedback!",
      })
    } catch (error) {
      toast({
        title: "Error",
        description: "Failed to submit review",
        variant: "destructive",
      })
    } finally {
      setSubmittingReview(false)
    }
  }

  if (!product) {
    return <div>Chargement...</div>
  }

  return (
    <div className="min-h-screen bg-background">
      <main className="container mx-auto px-4 py-8">
        <div className="grid md:grid-cols-2 gap-8">
          {/* Product Image */}
          <div className="aspect-square bg-gradient-to-br from-pink-100 to-purple-100 rounded-lg flex items-center justify-center overflow-hidden">
            {product.imageUrl ? (
              <img 
                src={product.imageUrl} 
                alt={product.name}
                className="w-full h-full object-cover"
              />
            ) : (
              <span className="text-6xl">🧴</span>
            )}
          </div>
          
          <div className="space-y-6">
            <div>
              <h1 className="text-3xl font-bold">{product.name}</h1>
              <p className="text-xl text-muted-foreground">{product.brand}</p>
            </div>

            <div className="flex items-center gap-4">
              <Badge variant="secondary">{product.gender}</Badge>
              {product.isFeatured && <Badge>Vedette</Badge>}
            </div>

            <p className="text-lg">{product.description}</p>

            <div className="space-y-4">
              <div>
                <h3 className="font-semibold mb-2">Taille</h3>
                <div className="flex gap-2">
                  {product.variants?.map((variant: any) => (
                    <Button
                      key={variant.id}
                      variant={selectedVariant?.id === variant.id ? "default" : "outline"}
                      onClick={() => setSelectedVariant(variant)}
                    >
                      {variant.size}
                    </Button>
                  ))}
                </div>
              </div>

              {selectedVariant && (
                <div>
                  <p className="text-3xl font-bold">{formatPrice(selectedVariant.price)}</p>
                  <p className="text-sm text-muted-foreground">
                    {selectedVariant.stock > 0 ? `${selectedVariant.stock} en stock` : "Rupture de stock"}
                  </p>
                </div>
              )}

              <div className="flex items-center gap-4">
                <div className="flex items-center gap-2">
                  <Button variant="outline" size="icon" onClick={() => setQuantity(Math.max(1, quantity - 1))}>
                    -
                  </Button>
                  <span className="w-12 text-center">{quantity}</span>
                  <Button variant="outline" size="icon" onClick={() => setQuantity(quantity + 1)}>
                    +
                  </Button>
                </div>

                <Button className="flex-1" onClick={handleAddToCart}>
                  <ShoppingCart className="mr-2 h-4 w-4" />
                  Ajouter au panier
                </Button>

                <Button variant="outline" size="icon" onClick={handleToggleWishlist}>
                  <Heart className={`h-4 w-4 ${isInWishlist(product.id) ? "fill-current" : ""}`} />
                </Button>
              </div>
            </div>
          </div>
        </div>

        <div className="mt-12">
          <h2 className="text-2xl font-bold mb-6">Customer Reviews</h2>
          
          {/* Add Review Form */}
          {isAuthenticated && (
            <Card className="mb-6">
              <CardContent className="pt-6">
                <h3 className="font-semibold mb-4">Write a Review</h3>
                <form onSubmit={handleSubmitReview} className="space-y-4">
                  <div>
                    <label className="text-sm font-medium mb-2 block">Rating</label>
                    <div className="flex gap-2">
                      {Array.from({ length: 5 }).map((_, i) => (
                        <button
                          key={i}
                          type="button"
                          onClick={() => setRating(i + 1)}
                          className="focus:outline-none"
                        >
                          <Star
                            className={`h-6 w-6 cursor-pointer transition ${
                              i < rating ? "fill-yellow-400 text-yellow-400" : "text-gray-300 hover:text-yellow-400"
                            }`}
                          />
                        </button>
                      ))}
                    </div>
                  </div>
                  <div>
                    <label className="text-sm font-medium mb-2 block">Comment</label>
                    <Textarea
                      value={comment}
                      onChange={(e) => setComment(e.target.value)}
                      placeholder="Share your thoughts about this perfume..."
                      rows={4}
                      required
                    />
                  </div>
                  <Button type="submit" disabled={submittingReview}>
                    {submittingReview ? "Submitting..." : "Submit Review"}
                  </Button>
                </form>
              </CardContent>
            </Card>
          )}
          
          <div className="space-y-4">
            {reviews.length === 0 ? (
              <p className="text-muted-foreground">No reviews yet. Be the first to review this product!</p>
            ) : (
              reviews.map((review) => (
                <Card key={review.id}>
                  <CardContent className="pt-6">
                    <div className="flex items-center gap-2 mb-2">
                      <div className="flex">
                        {Array.from({ length: 5 }).map((_, i) => (
                          <Star
                            key={i}
                            className={`h-4 w-4 ${i < review.rating ? "fill-yellow-400 text-yellow-400" : "text-gray-300"}`}
                          />
                        ))}
                      </div>
                      <span className="text-sm text-muted-foreground">{review.user?.username}</span>
                    </div>
                    <p>{review.comment}</p>
                  </CardContent>
                </Card>
              ))
            )}
          </div>
        </div>
      </main>
    </div>
  )
}
