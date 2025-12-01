"use client"

import { X, Trash2, ShoppingBag } from "lucide-react"
import { useCart } from "@/contexts/CartContext"
import { useRouter } from "next/navigation"
import Image from "next/image"

export default function Cart({ setCartOpen }: { setCartOpen: (open: boolean) => void }) {
  const { items, updateQuantity, removeItem, total, isLoading } = useCart()
  const router = useRouter()

  const handleCheckout = () => {
    setCartOpen(false)
    router.push("/checkout")
  }

  return (
    <div className="fixed inset-0 z-50 bg-black/50 flex items-end md:items-center justify-end md:justify-center">
      <div className="bg-white w-full md:w-96 max-h-[90vh] overflow-y-auto rounded-t-2xl md:rounded-2xl shadow-2xl">
        {/* Header */}
        <div className="sticky top-0 bg-white border-b border-border p-6 flex items-center justify-between">
          <h2 className="text-2xl font-serif font-bold text-foreground">Your Cart</h2>
          <button onClick={() => setCartOpen(false)} className="p-2 hover:bg-muted rounded-lg transition">
            <X className="w-6 h-6" />
          </button>
        </div>

        {/* Items */}
        {isLoading ? (
          <div className="p-6 text-center">
            <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary mx-auto"></div>
            <p className="mt-2 text-muted-foreground">Loading cart...</p>
          </div>
        ) : items.length === 0 ? (
          <div className="p-12 text-center">
            <ShoppingBag className="w-16 h-16 mx-auto text-muted-foreground/30 mb-4" />
            <p className="text-lg font-medium text-foreground mb-2">Your cart is empty</p>
            <p className="text-sm text-muted-foreground mb-6">Add some perfumes to get started!</p>
            <button
              onClick={() => {
                setCartOpen(false)
                router.push("/products")
              }}
              className="px-6 py-2 bg-primary text-primary-foreground rounded-lg hover:opacity-90 transition"
            >
              Browse Products
            </button>
          </div>
        ) : (
          <>
            <div className="p-6 space-y-4">
              {items.map((item: any) => (
                <div key={item.id} className="flex gap-4 border-b border-border pb-4">
                  <div className="relative w-20 h-20 flex-shrink-0">
                    <Image
                      src={item.variant?.product?.imageUrl || "/placeholder.svg"}
                      alt={item.variant?.product?.name || "Product"}
                      fill
                      className="object-cover rounded"
                    />
                  </div>
                  <div className="flex-1 min-w-0">
                    <h3 className="font-bold text-foreground truncate">
                      {item.variant?.product?.name || "Product"}
                    </h3>
                    <p className="text-sm text-muted-foreground">
                      {item.variant?.size || "N/A"}
                    </p>
                    <p className="text-primary font-bold">
                      €{item.unitPrice?.toFixed(2) || "0.00"}
                    </p>
                    <div className="flex items-center gap-2 mt-2">
                      <button
                        onClick={() => updateQuantity(item.id, item.quantity - 1)}
                        disabled={isLoading}
                        className="px-2 py-1 border border-border rounded hover:bg-muted transition disabled:opacity-50"
                      >
                        -
                      </button>
                      <span className="w-8 text-center">{item.quantity}</span>
                      <button
                        onClick={() => updateQuantity(item.id, item.quantity + 1)}
                        disabled={isLoading}
                        className="px-2 py-1 border border-border rounded hover:bg-muted transition disabled:opacity-50"
                      >
                        +
                      </button>
                      <button
                        onClick={() => removeItem(item.id)}
                        disabled={isLoading}
                        className="ml-auto p-1 text-destructive hover:bg-destructive/10 rounded transition disabled:opacity-50"
                      >
                        <Trash2 className="w-4 h-4" />
                      </button>
                    </div>
                  </div>
                </div>
              ))}
            </div>

            {/* Footer */}
            <div className="sticky bottom-0 bg-white border-t border-border p-6 space-y-4">
              <div className="flex items-center justify-between text-lg font-bold">
                <span>Total:</span>
                <span className="text-primary text-2xl">€{total.toFixed(2)}</span>
              </div>
              <button
                onClick={handleCheckout}
                disabled={isLoading}
                className="w-full bg-primary text-primary-foreground py-3 rounded-lg font-bold hover:opacity-90 transition disabled:opacity-50"
              >
                Checkout
              </button>
            </div>
          </>
        )}
      </div>
    </div>
  )
}
