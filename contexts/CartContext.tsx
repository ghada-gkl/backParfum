"use client"

import React, { createContext, useContext, useState, useEffect, useCallback } from "react"
import { useAuth } from "./AuthContext"
import * as api from "@/lib/api"

interface CartItem {
  id: number
  variantId: number
  productName: string
  size: string
  price: number
  quantity: number
  imageUrl?: string
}

interface CartContextType {
  items: CartItem[]
  itemCount: number
  total: number
  addItem: (variantId: number, quantity: number) => Promise<void>
  updateQuantity: (itemId: number, quantity: number) => Promise<void>
  removeItem: (itemId: number) => Promise<void>
  clearCart: () => Promise<void>
  refreshCart: () => Promise<void>
  isLoading: boolean
}

const CartContext = createContext<CartContextType | undefined>(undefined)

export function CartProvider({ children }: { children: React.ReactNode }) {
  const { user, isAuthenticated } = useAuth()
  const [items, setItems] = useState<CartItem[]>([])
  const [isLoading, setIsLoading] = useState(false)

  const refreshCart = useCallback(async () => {
    if (!isAuthenticated || !user) {
      setItems([])
      return
    }
    
    try {
      setIsLoading(true)
      const cart = await api.fetchCart()
      // Transform items to ensure price is a number
      const transformedItems = (cart.items || []).map((item: any) => ({
        ...item,
        price: typeof item.unitPrice === 'number' ? item.unitPrice : parseFloat(item.unitPrice || 0)
      }))
      setItems(transformedItems)
    } catch (error: any) {
      // Silently handle authentication errors
      if (error?.message?.includes('401')) {
        setItems([])
      } else {
        console.error("Failed to fetch cart:", error)
        setItems([])
      }
    } finally {
      setIsLoading(false)
    }
  }, [isAuthenticated, user])

  useEffect(() => {
    if (isAuthenticated && user) {
      refreshCart()
    } else {
      setItems([])
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [isAuthenticated, user])

  const addItem = async (variantId: number, quantity: number) => {
    if (!user) throw new Error("User not authenticated")
    
    try {
      setIsLoading(true)
      await api.addToCart(variantId, quantity)
      await refreshCart()
    } catch (error) {
      console.error("Failed to add to cart:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const updateQuantity = async (itemId: number, quantity: number) => {
    if (!user) throw new Error("User not authenticated")
    
    try {
      setIsLoading(true)
      await api.updateCartItem(itemId, quantity)
      await refreshCart()
    } catch (error) {
      console.error("Failed to update cart item:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const removeItem = async (itemId: number) => {
    if (!user) throw new Error("User not authenticated")
    
    try {
      setIsLoading(true)
      await api.removeFromCart(itemId)
      await refreshCart()
    } catch (error) {
      console.error("Failed to remove from cart:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const clearCart = async () => {
    if (!user) throw new Error("User not authenticated")
    
    try {
      setIsLoading(true)
      await api.clearCart()
      setItems([])
    } catch (error) {
      console.error("Failed to clear cart:", error)
      throw error
    } finally {
      setIsLoading(false)
    }
  }

  const itemCount = items.reduce((sum, item) => sum + item.quantity, 0)
  const total = items.reduce((sum, item) => sum + item.price * item.quantity, 0)

  return (
    <CartContext.Provider
      value={{
        items,
        itemCount,
        total,
        addItem,
        updateQuantity,
        removeItem,
        clearCart,
        refreshCart,
        isLoading,
      }}
    >
      {children}
    </CartContext.Provider>
  )
}

export function useCart() {
  const context = useContext(CartContext)
  if (context === undefined) {
    throw new Error("useCart must be used within a CartProvider")
  }
  return context
}
