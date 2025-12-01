package com.example.demo.repository;

import com.example.demo.domain.Order;
<<<<<<< HEAD
import com.example.demo.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    List<Order> findByStatus(OrderStatus status);
}

=======
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
