package com.example.demo.repository;

import com.example.demo.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

<<<<<<< HEAD
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByProviderRef(String providerRef);
}

=======
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
