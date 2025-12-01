const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8081/api"

// Helper function for API calls
export async function apiCall<T>(endpoint: string, options?: RequestInit): Promise<T> {
  try {
    const res = await fetch(`${API_BASE_URL}${endpoint}`, {
      ...options,
      cache: "no-store",
      credentials: "include", // Include cookies for authentication
      headers: {
        "Content-Type": "application/json",
        ...options?.headers,
      },
    })
    
    if (!res.ok) {
      const error = new Error(`API call failed: ${res.status}`)
      // Don't log 401 errors to console as they're expected for unauthenticated users
      if (res.status !== 401) {
        console.error(`API Error [${endpoint}]:`, error)
      }
      throw error
    }
    
    // Handle 204 No Content responses
    if (res.status === 204 || res.headers.get('content-length') === '0') {
      return undefined as T
    }
    
    return res.json()
  } catch (error) {
    // Only log non-401 fetch errors
    if (!(error instanceof Error && error.message.includes('401'))) {
      console.error(`API Error [${endpoint}]:`, error)
    }
    throw error
  }
}

// Products
export async function fetchProducts() {
  try {
    console.log("[v0] Fetching products from:", `${API_BASE_URL}/products`)
    const res = await fetch(`${API_BASE_URL}/products`, {
      cache: "no-store",
    })
    console.log("[v0] Response status:", res.status)
    if (!res.ok) throw new Error(`Failed to fetch products: ${res.status}`)
    const data = await res.json()
    console.log("[v0] Fetched products:", data)
    return data
  } catch (error) {
    console.error("[v0] Error fetching products:", error)
    return []
  }
}

export async function fetchProductById(id: string) {
  return apiCall<any>(`/products/${id}`)
}

export async function fetchProductsByGender(gender: string) {
  return apiCall<any[]>(`/products/gender/${gender}`)
}

export async function fetchProductsByCategory(categoryId: number) {
  return apiCall<any[]>(`/products/category/${categoryId}`)
}

export async function searchProducts(keyword: string) {
  return apiCall<any[]>(`/products/search?keyword=${encodeURIComponent(keyword)}`)
}

export async function fetchFeaturedProducts() {
  return apiCall<any[]>(`/products/featured`)
}

// Categories
export async function fetchCategories() {
  try {
    console.log("[v0] Fetching categories from:", `${API_BASE_URL}/categories`)
    const res = await fetch(`${API_BASE_URL}/categories`, {
      cache: "no-store",
    })
    console.log("[v0] Response status:", res.status)
    if (!res.ok) throw new Error(`Failed to fetch categories: ${res.status}`)
    const data = await res.json()
    console.log("[v0] Fetched categories:", data)
    return data
  } catch (error) {
    console.error("[v0] Error fetching categories:", error)
    return []
  }
}

// Cart - Backend uses authentication context, not userId in path
export async function fetchCart() {
  return apiCall<any>(`/cart`)
}

export async function addToCart(variantId: number, quantity: number) {
  return apiCall<any>(`/cart/items`, {
    method: "POST",
    body: JSON.stringify({ variantId, quantity }),
  })
}

export async function updateCartItem(itemId: number, quantity: number) {
  return apiCall<any>(`/cart/items/${itemId}`, {
    method: "PUT",
    body: JSON.stringify({ quantity }),
  })
}

export async function removeFromCart(itemId: number) {
  return apiCall<void>(`/cart/items/${itemId}`, {
    method: "DELETE",
  })
}

export async function clearCart() {
  return apiCall<void>(`/cart/clear`, {
    method: "DELETE",
  })
}

// Orders
export async function checkout() {
  return apiCall<any>(`/orders/checkout`, {
    method: "POST",
  })
}

export async function fetchUserOrders(userId: number) {
  return apiCall<any[]>(`/orders/user/${userId}`)
}

export async function fetchOrderById(orderId: number) {
  return apiCall<any>(`/orders/${orderId}`)
}

// Reviews
export async function fetchProductReviews(productId: number) {
  return apiCall<any[]>(`/reviews/product/${productId}`)
}

export async function fetchProductReviewStats(productId: number) {
  return apiCall<{ averageRating: number; reviewCount: number }>(`/reviews/product/${productId}/stats`)
}

export async function createReview(productId: number, userId: number, rating: number, comment: string) {
  return apiCall<any>(`/reviews`, {
    method: "POST",
    body: JSON.stringify({ productId, userId, rating, comment }),
  })
}

export async function deleteReview(reviewId: number, userId: number) {
  return apiCall<void>(`/reviews/${reviewId}?userId=${userId}`, {
    method: "DELETE",
  })
}

// Wishlist
export async function fetchWishlist(userId: number) {
  return apiCall<any[]>(`/wishlist/${userId}`)
}

export async function checkWishlist(userId: number, productId: number) {
  return apiCall<{ inWishlist: boolean }>(`/wishlist/${userId}/check/${productId}`)
}

export async function addToWishlist(userId: number, productId: number) {
  return apiCall<any>(`/wishlist`, {
    method: "POST",
    body: JSON.stringify({ userId, productId }),
  })
}

export async function removeFromWishlist(userId: number, productId: number) {
  return apiCall<void>(`/wishlist/${userId}/${productId}`, {
    method: "DELETE",
  })
}

export async function toggleWishlist(userId: number, productId: number) {
  return apiCall<void>(`/wishlist/toggle`, {
    method: "POST",
    body: JSON.stringify({ userId, productId }),
  })
}

// Addresses
export async function fetchUserAddresses(userId: number) {
  return apiCall<any[]>(`/addresses/user/${userId}`)
}

export async function fetchDefaultAddress(userId: number) {
  return apiCall<any>(`/addresses/user/${userId}/default`)
}

export async function createAddress(address: any) {
  return apiCall<any>(`/addresses`, {
    method: "POST",
    body: JSON.stringify(address),
  })
}

export async function updateAddress(addressId: number, address: any) {
  return apiCall<any>(`/addresses/${addressId}`, {
    method: "PUT",
    body: JSON.stringify(address),
  })
}

export async function deleteAddress(addressId: number, userId: number) {
  return apiCall<void>(`/addresses/${addressId}?userId=${userId}`, {
    method: "DELETE",
  })
}

// Users
export async function fetchUserById(userId: number) {
  return apiCall<any>(`/users/${userId}`)
}

export async function updateUserProfile(userId: number, profile: any) {
  return apiCall<any>(`/users/${userId}`, {
    method: "PUT",
    body: JSON.stringify(profile),
  })
}

// Auth
export async function login(username: string, password: string) {
  return apiCall<any>(`/auth/login`, {
    method: "POST",
    body: JSON.stringify({ username, password }),
  })
}

export async function register(username: string, email: string, password: string) {
  return apiCall<any>(`/auth/register`, {
    method: "POST",
    body: JSON.stringify({ username, email, password }),
  })
}

export function formatPrice(price: number): string {
  return new Intl.NumberFormat("ar-TN", {
    style: "currency",
    currency: "TND",
  }).format(price)
}

// Payments
export async function createCheckoutSession(orderId: number) {
  return apiCall<{ sessionId: string; url: string }>(`/payments/create-checkout-session`, {
    method: "POST",
    body: JSON.stringify({ orderId }),
  })
}

// Admin endpoints
export async function fetchAllUsers() {
  return apiCall<any[]>(`/users`)
}

export async function deleteUser(userId: number) {
  return apiCall<void>(`/users/${userId}`, {
    method: "DELETE",
  })
}

export async function fetchAllOrders() {
  return apiCall<any[]>(`/orders`)
}

export async function deleteOrder(orderId: number) {
  return apiCall<void>(`/orders/${orderId}`, {
    method: "DELETE",
  })
}

export async function updateProduct(productId: number, data: any) {
  return apiCall<any>(`/products/${productId}`, {
    method: "PUT",
    body: JSON.stringify(data),
  })
}

export async function deleteProduct(productId: number) {
  return apiCall<void>(`/products/${productId}`, {
    method: "DELETE",
  })
}

export async function createProduct(data: any) {
  return apiCall<any>(`/products`, {
    method: "POST",
    body: JSON.stringify(data),
  })
}

export async function updateVariant(variantId: number, data: any) {
  return apiCall<any>(`/products/variants/${variantId}`, {
    method: "PUT",
    body: JSON.stringify(data),
  })
}

export async function deleteVariant(variantId: number) {
  return apiCall<void>(`/products/variants/${variantId}`, {
    method: "DELETE",
  })
}

export async function fetchAdminStats() {
  return apiCall<{
    totalUsers: number
    totalProducts: number
    totalOrders: number
    pendingOrders: number
    totalRevenue: number
  }>(`/admin/stats`)
}

export async function updateOrderStatus(orderId: number, status: string) {
  return apiCall<any>(`/orders/${orderId}/status`, {
    method: "PUT",
    body: JSON.stringify({ status }),
  })
}
