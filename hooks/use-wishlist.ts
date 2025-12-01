import { useState, useEffect } from "react"
import { useAuth } from "@/contexts/AuthContext"
import * as api from "@/lib/api"

export function useWishlist() {
  const { user, isAuthenticated } = useAuth()
  const [wishlistItems, setWishlistItems] = useState<any[]>([])
  const [isLoading, setIsLoading] = useState(false)

  const refreshWishlist = async () => {
    if (!isAuthenticated || !user) return

    try {
      setIsLoading(true)
      const items = await api.fetchWishlist(user.id)
      setWishlistItems(items)
    } catch (error: any) {
      // Silently handle authentication errors
      if (!error?.message?.includes('401')) {
        console.error("Failed to fetch wishlist:", error)
      }
      setWishlistItems([])
    } finally {
      setIsLoading(false)
    }
  }

  useEffect(() => {
    if (isAuthenticated && user) {
      refreshWishlist()
    } else {
      setWishlistItems([])
    }
  }, [isAuthenticated, user])

  const isInWishlist = (productId: number) => {
    return wishlistItems.some((item) => item.product.id === productId)
  }

  const toggleWishlist = async (productId: number) => {
    if (!user) throw new Error("User not authenticated")

    try {
      setIsLoading(true)
      await api.toggleWishlist(user.id, productId)
      await refreshWishlist()
    } catch (error) {
      console.error("Failed to toggle wishlist:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const addToWishlist = async (productId: number) => {
    if (!user) throw new Error("User not authenticated")

    try {
      setIsLoading(true)
      await api.addToWishlist(user.id, productId)
      await refreshWishlist()
    } catch (error) {
      console.error("Failed to add to wishlist:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const removeFromWishlist = async (productId: number) => {
    if (!user) throw new Error("User not authenticated")

    try {
      setIsLoading(true)
      await api.removeFromWishlist(user.id, productId)
      await refreshWishlist()
    } catch (error) {
      console.error("Failed to remove from wishlist:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  return {
    wishlistItems,
    isLoading,
    isInWishlist,
    toggleWishlist,
    addToWishlist,
    removeFromWishlist,
    refreshWishlist,
  }
}
