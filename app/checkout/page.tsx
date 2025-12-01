"use client"

import { useEffect, useState } from "react"
import { useRouter } from "next/navigation"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card"
import { Separator } from "@/components/ui/separator"
import { Loader2 } from "lucide-react"
import { createCheckoutSession } from "@/lib/api"
import { useAuth } from "@/contexts/AuthContext"
import { useCart } from "@/contexts/CartContext"
import { loadStripe } from "@stripe/stripe-js"

const stripePromise = loadStripe(process.env.NEXT_PUBLIC_STRIPE_PUBLISHABLE_KEY || "")

export default function CheckoutPage() {
  const router = useRouter()
  const { user } = useAuth()
  const { items, total } = useCart()
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    if (!user) {
      router.push("/auth/login?redirect=/checkout")
    }
  }, [user, router])

  const handleCheckout = async () => {
    if (!items || items.length === 0) {
      setError("Your cart is empty")
      return
    }

    try {
      setLoading(true)
      setError(null)

      // First, create an order by calling checkout endpoint
      const checkoutResponse = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/orders/checkout`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        credentials: "include",
      })

      if (!checkoutResponse.ok) {
        throw new Error("Failed to create order")
      }

      const order = await checkoutResponse.json()

      // Create Stripe checkout session
      const { url } = await createCheckoutSession(order.id)

      // Redirect to Stripe checkout
      window.location.href = url
    } catch (err) {
      console.error("Checkout error:", err)
      setError(err instanceof Error ? err.message : "Failed to process checkout")
      setLoading(false)
    }
  }

  if (!user) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-background">
        <Card className="max-w-md w-full">
          <CardHeader>
            <CardTitle>Authentication Required</CardTitle>
            <CardDescription>Please login to continue with checkout</CardDescription>
          </CardHeader>
        </Card>
      </div>
    )
  }

  if (!items || items.length === 0) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-background p-4">
        <Card className="max-w-md w-full">
          <CardHeader>
            <CardTitle>Your cart is empty</CardTitle>
            <CardDescription>Add some products to your cart before checking out</CardDescription>
          </CardHeader>
          <CardContent>
            <Button onClick={() => router.push("/products")} className="w-full">
              Browse Products
            </Button>
          </CardContent>
        </Card>
      </div>
    )
  }

  return (
    <div className="min-h-screen bg-background py-12">
      <div className="max-w-3xl mx-auto px-4">
        <h1 className="text-3xl font-bold mb-8">Checkout</h1>

        <div className="grid gap-6">
          {/* Order Summary */}
          <Card>
            <CardHeader>
              <CardTitle>Order Summary</CardTitle>
              <CardDescription>Review your items before payment</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {items.map((item: any) => (
                  <div key={item.id} className="flex justify-between items-start">
                    <div className="flex-1">
                      <h3 className="font-medium">
                        {item.variant?.product?.name || "Product"} - {item.variant?.size || "N/A"}
                      </h3>
                      <p className="text-sm text-muted-foreground">
                        Quantity: {item.quantity}
                      </p>
                    </div>
                    <p className="font-medium">€{(item.unitPrice * item.quantity).toFixed(2)}</p>
                  </div>
                ))}
                
                <Separator />
                
                <div className="flex justify-between items-center text-lg font-bold">
                  <span>Total</span>
                  <span>€{total.toFixed(2)}</span>
                </div>
              </div>
            </CardContent>
          </Card>

          {/* Payment Section */}
          <Card>
            <CardHeader>
              <CardTitle>Payment</CardTitle>
              <CardDescription>Secure payment powered by Stripe</CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              {error && (
                <div className="p-4 bg-red-50 border border-red-200 rounded-md text-red-600 text-sm">
                  {error}
                </div>
              )}

              {/* Test Card Information */}
              <div className="p-4 bg-blue-50 border border-blue-200 rounded-md">
                <h4 className="font-semibold text-sm text-blue-900 mb-2">Test Mode - Use Test Card</h4>
                <div className="space-y-1 text-sm text-blue-800">
                  <p><span className="font-medium">Card Number:</span> 4242 4242 4242 4242</p>
                  <p><span className="font-medium">Expiry:</span> Any future date (e.g., 12/34)</p>
                  <p><span className="font-medium">CVC:</span> Any 3 digits (e.g., 123)</p>
                  <p><span className="font-medium">ZIP:</span> Any 5 digits (e.g., 12345)</p>
                </div>
              </div>

              <Button
                onClick={handleCheckout}
                disabled={loading}
                className="w-full"
                size="lg"
              >
                {loading ? (
                  <>
                    <Loader2 className="mr-2 h-4 w-4 animate-spin" />
                    Processing...
                  </>
                ) : (
                  <>Proceed to Payment</>
                )}
              </Button>

              <p className="text-xs text-center text-muted-foreground">
                You will be redirected to Stripe to complete your payment securely
              </p>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  )
}
