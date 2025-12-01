"use client"

import { Heart, ShoppingBag, Star } from "lucide-react"
import { formatPrice } from "@/lib/api"
import Link from "next/link"
import { useAuth } from "@/contexts/AuthContext"
import { useCart } from "@/contexts/CartContext"
import { useWishlist } from "@/hooks/use-wishlist"
import { useToast } from "@/hooks/use-toast"
import { useRouter } from "next/navigation"

export default function ProductCard({ product }: any) {
  const { isAuthenticated } = useAuth()
  const { addItem } = useCart()
  const { isInWishlist, toggleWishlist } = useWishlist()
  const { toast } = useToast()
  const router = useRouter()

  const handleAddToCart = async (e: React.MouseEvent) => {
    e.preventDefault()
    e.stopPropagation()

    if (!isAuthenticated) {
      toast({
        title: "Connexion requise",
        description: "Veuillez vous connecter pour ajouter au panier",
      })
      router.push("/auth/login")
      return
    }

    if (!product.variants || product.variants.length === 0) {
      toast({
        title: "Erreur",
        description: "Aucune taille disponible",
        variant: "destructive",
      })
      return
    }

    try {
      // Add the first available variant by default
      const firstVariant = product.variants[0]
      await addItem(firstVariant.id, 1)
      toast({
        title: "Ajouté au panier",
        description: `${product.name} (${firstVariant.size})`,
      })
    } catch (error) {
      toast({
        title: "Erreur",
        description: "Impossible d'ajouter au panier",
        variant: "destructive",
      })
    }
  }

  const handleToggleFavorite = async (e: React.MouseEvent) => {
    e.preventDefault()
    e.stopPropagation()

    if (!isAuthenticated) {
      toast({
        title: "Connexion requise",
        description: "Veuillez vous connecter",
      })
      router.push("/auth/login")
      return
    }

    try {
      await toggleWishlist(product.id)
      toast({
        title: isInWishlist(product.id) ? "Retiré des favoris" : "Ajouté aux favoris",
        description: product.name,
      })
    } catch (error) {
      toast({
        title: "Erreur",
        description: "Impossible de mettre à jour",
        variant: "destructive",
      })
    }
  }

  // Get the first variant's price for display
  const displayPrice = product.variants && product.variants.length > 0 
    ? product.variants[0].price 
    : 0

  return (
    <Link href={`/products/${product.id}`}>
      <div className="bg-card border border-border rounded-lg overflow-hidden hover:shadow-lg transition-shadow cursor-pointer">
        {/* Image Container */}
        <div className="relative overflow-hidden bg-secondary/20 aspect-square">
          {product.isFeatured && (
            <div className="absolute top-4 right-4 bg-accent text-accent-foreground text-xs font-bold px-3 py-1 rounded-full z-10">
              Vedette
            </div>
          )}
          {product.imageUrl ? (
            <img
              src={product.imageUrl}
              alt={product.name}
              className="w-full h-full object-cover hover:scale-110 transition-transform duration-300"
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center text-6xl">
              🧴
            </div>
          )}
          <button
            onClick={handleToggleFavorite}
            className="absolute top-4 left-4 p-2 bg-white rounded-full shadow-md hover:bg-accent hover:text-white transition z-10"
          >
            <Heart className={`w-5 h-5 ${isInWishlist(product.id) ? "fill-current text-accent" : ""}`} />
          </button>
        </div>

        {/* Content */}
        <div className="p-6">
          <div className="flex items-center gap-2 mb-2">
            <span className="text-xs font-semibold text-primary">{product.brand}</span>
            <span className="text-xs text-muted-foreground">• {product.gender}</span>
          </div>
          
          <h3 className="font-serif text-lg font-bold text-foreground mb-2 line-clamp-1">
            {product.name}
          </h3>

          <p className="text-sm text-muted-foreground mb-4 line-clamp-2">
            {product.description}
          </p>

          {/* Price and Button */}
          <div className="flex items-center justify-between">
            <span className="text-2xl font-serif font-bold text-primary">
              {formatPrice(displayPrice)}
            </span>
            <button
              onClick={handleAddToCart}
              className="p-2 bg-primary text-primary-foreground rounded-lg hover:opacity-90 transition"
            >
              <ShoppingBag className="w-5 h-5" />
            </button>
          </div>
        </div>
      </div>
    </Link>
  )
}
