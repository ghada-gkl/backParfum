package com.example.demo.repository;

import com.example.demo.domain.Cart;
import com.example.demo.domain.CartStatus;
import com.example.demo.domain.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findFirstByUserAndStatusOrderByIdDesc(AppUser user, CartStatus status);
}
<<<<<<< HEAD

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
