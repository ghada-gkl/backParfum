package com.example.demo.controller;

import com.example.demo.domain.Order;
<<<<<<< HEAD
import com.example.demo.domain.OrderStatus;
import com.example.demo.dto.OrderDTO;
import com.example.demo.service.OrderService;
import lombok.Data;
=======
import com.example.demo.service.OrderService;
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

<<<<<<< HEAD
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
=======
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(){
        return ResponseEntity.ok(orderService.checkout());
    }
<<<<<<< HEAD

    @GetMapping("/user/{userId}")
    public List<OrderDTO> getUserOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId).stream()
                .map(OrderDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId)
                .map(OrderDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderDTO> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestBody UpdateOrderStatusRequest request) {
        Order order = orderService.updateOrderStatus(orderId, request.status);
        return ResponseEntity.ok(OrderDTO.fromEntity(order));
    }

    @GetMapping
    public List<OrderDTO> getAllOrders() {
        return orderService.getAllOrders().stream()
                .map(OrderDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class UpdateOrderStatusRequest {
        private OrderStatus status;
    }
}

=======
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
