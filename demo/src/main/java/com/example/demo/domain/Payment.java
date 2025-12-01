package com.example.demo.domain;

<<<<<<< HEAD
import com.fasterxml.jackson.annotation.JsonIgnore;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
<<<<<<< HEAD
    @JsonIgnore
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @CreatedDate
    @Column(updatable = false)
    private Instant createdAt;

    @Column(length = 100)
    private String providerRef;
}
<<<<<<< HEAD

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
