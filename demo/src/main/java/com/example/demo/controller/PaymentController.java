package com.example.demo.controller;

<<<<<<< HEAD
import com.example.demo.domain.Order;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.StripeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final StripeService stripeService;
    private final OrderRepository orderRepository;

    @PostMapping("/create-checkout-session")
    public ResponseEntity<?> createCheckoutSession(@RequestBody Map<String, Long> request, 
                                                   Authentication authentication) {
        try {
            Long orderId = request.get("orderId");
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            // Verify order belongs to authenticated user
            String username = authentication.getName();
            if (!order.getUser().getUsername().equals(username)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "Unauthorized"));
            }

            String checkoutUrl = stripeService.createCheckoutSession(order);

            Map<String, String> response = new HashMap<>();
            response.put("url", checkoutUrl);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error creating checkout session: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to create checkout session: " + e.getMessage()));
        }
    }

    @PostMapping("/webhook")
    public ResponseEntity<?> handleWebhook(@RequestBody String payload,
                                          @RequestHeader(value = "Stripe-Signature", required = false) String sigHeader) {
        try {
            log.info("Stripe webhook temporarily disabled");
            return ResponseEntity.ok(Map.of("received", true));
        } catch (Exception e) {
            log.error("Webhook error: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}

=======
import com.example.demo.domain.Payment;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/order/{orderId}")
    public ResponseEntity<Payment> create(@PathVariable Long orderId){
        return ResponseEntity.ok(paymentService.createPayment(orderId));
    }

    @PostMapping("/{paymentId}/paid")
    public ResponseEntity<Payment> markPaid(@PathVariable Long paymentId){
        return ResponseEntity.ok(paymentService.markPaid(paymentId));
    }
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
