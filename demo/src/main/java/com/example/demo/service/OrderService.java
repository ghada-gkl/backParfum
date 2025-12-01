package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
<<<<<<< HEAD
import java.util.Optional;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final CartService cartService;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductVariantRepository variantRepository;

    public Order checkout(){
        Cart cart = cartService.getOrCreateOpenCart();
        if(cart.getItems().isEmpty()) throw new IllegalStateException("Panier vide");
        // reduce stock
        cart.getItems().forEach(ci -> {
            ProductVariant v = ci.getVariant();
            if(v.getStock() < ci.getQuantity()) throw new IllegalStateException("Stock insuffisant pour "+v.getId());
            v.setStock(v.getStock() - ci.getQuantity());
            variantRepository.save(v);
        });
        Order order = Order.builder()
                .user(cart.getUser())
                .status(OrderStatus.CREATED)
                .total(cart.getTotal())
                .build();
        order = orderRepository.save(order);
        final Order finalOrder = order;
        order.getItems().addAll(cart.getItems().stream().map(ci -> {
            OrderItem oi = OrderItem.builder()
                    .order(finalOrder)
                    .variant(ci.getVariant())
                    .quantity(ci.getQuantity())
                    .unitPrice(ci.getUnitPrice())
                    .lineTotal(ci.getLineTotal())
                    .build();
            return orderItemRepository.save(oi);
        }).collect(Collectors.toList()));
        order.setTotal(order.getItems().stream().map(OrderItem::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        // close cart
        cart.setStatus(CartStatus.CHECKED_OUT);
        return orderRepository.save(order);
    }
<<<<<<< HEAD
    
    public java.util.List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
    
    public Optional<Order> getOrderById(Long orderId) {
        return orderRepository.findById(orderId);
    }
    
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public java.util.List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}

=======
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
