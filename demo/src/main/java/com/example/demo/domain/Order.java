package com.example.demo.domain;

<<<<<<< HEAD
import com.fasterxml.jackson.annotation.JsonIgnore;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
<<<<<<< HEAD
    @JsonIgnore
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    private AppUser user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

<<<<<<< HEAD
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipping_address_id")
    private Address shippingAddress;

    @Column(length = 500)
    private String notes;

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    @CreatedDate
    @Column(updatable = false)
    private Instant createdAt;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
<<<<<<< HEAD
    @JsonIgnore
    private Payment payment;
}

=======
    private Payment payment;
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
