package com.example.demo.controller;

import com.example.demo.domain.OrderStatus;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    @GetMapping("/stats")
    public AdminStats getStats() {
        var allOrders = orderService.getAllOrders();
        var allProducts = productService.all();
        var allUsers = userService.getAllUsers();

        long totalRevenue = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED || o.getStatus() == OrderStatus.SHIPPED)
                .mapToLong(o -> o.getTotal().multiply(BigDecimal.valueOf(100)).longValue())
                .sum();

        long pendingOrders = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.CREATED || o.getStatus() == OrderStatus.PAID)
                .count();

        AdminStats stats = new AdminStats();
        stats.totalUsers = allUsers.size();
        stats.totalProducts = allProducts.size();
        stats.totalOrders = allOrders.size();
        stats.pendingOrders = pendingOrders;
        stats.totalRevenue = totalRevenue / 100.0;

        return stats;
    }

    @Data
    public static class AdminStats {
        public int totalUsers;
        public int totalProducts;
        public int totalOrders;
        public long pendingOrders;
        public double totalRevenue;
    }
}
