"use client"

import { useState } from "react"
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select"
import { updateOrderStatus } from "@/lib/api"

interface OrderStatusSelectProps {
  orderId: number
  currentStatus: string
  onStatusChange: () => void
}

const ORDER_STATUSES = [
  { value: "PENDING", label: "Pending" },
  { value: "PROCESSING", label: "Processing" },
  { value: "SHIPPED", label: "Shipped" },
  { value: "DELIVERED", label: "Delivered" },
  { value: "CANCELLED", label: "Cancelled" },
]

export function OrderStatusSelect({ orderId, currentStatus, onStatusChange }: OrderStatusSelectProps) {
  const [updating, setUpdating] = useState(false)

  const handleStatusChange = async (newStatus: string) => {
    if (newStatus === currentStatus) return

    setUpdating(true)
    try {
      await updateOrderStatus(orderId, newStatus)
      onStatusChange()
    } catch (error) {
      console.error("Failed to update order status:", error)
      alert("Failed to update order status. Please try again.")
    } finally {
      setUpdating(false)
    }
  }

  return (
    <Select value={currentStatus} onValueChange={handleStatusChange} disabled={updating}>
      <SelectTrigger className="w-[140px]">
        <SelectValue />
      </SelectTrigger>
      <SelectContent>
        {ORDER_STATUSES.map((status) => (
          <SelectItem key={status.value} value={status.value}>
            {status.label}
          </SelectItem>
        ))}
      </SelectContent>
    </Select>
  )
}
