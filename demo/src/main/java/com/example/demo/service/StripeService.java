package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.PaymentRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StripeService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Value("${stripe.webhook.secret:}")
    private String webhookSecret;

    @Value("${app.frontend.url:http://localhost:3000}")
    private String frontendUrl;

    public StripeService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
        log.info("Stripe API initialized");
    }

    @Transactional
    public String createCheckoutSession(Order order) {
        try {
            log.info("Creating Stripe checkout session for order: {}", order.getId());

            // Build line items from order items
            List<SessionCreateParams.LineItem> lineItems = new ArrayList<>();
            for (OrderItem item : order.getItems()) {
                SessionCreateParams.LineItem lineItem = SessionCreateParams.LineItem.builder()
                        .setPriceData(
                                SessionCreateParams.LineItem.PriceData.builder()
                                        .setCurrency("eur")
                                        .setUnitAmount((long) (item.getUnitPrice().doubleValue() * 100)) // Convert to cents
                                        .setProductData(
                                                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                        .setName(item.getVariant().getProduct().getName())
                                                        .setDescription(item.getVariant().getProduct().getBrand())
                                                        .addImage(item.getVariant().getProduct().getImageUrl())
                                                        .build()
                                        )
                                        .build()
                        )
                        .setQuantity((long) item.getQuantity())
                        .build();
                lineItems.add(lineItem);
            }

            // Create checkout session
            SessionCreateParams params = SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(frontendUrl + "/checkout/success?session_id={CHECKOUT_SESSION_ID}")
                    .setCancelUrl(frontendUrl + "/checkout/cancel")
                    .addAllLineItem(lineItems)
                    .putMetadata("order_id", String.valueOf(order.getId()))
                    .build();

            Session session = Session.create(params);
            log.info("Stripe session created successfully: {} with URL: {}", session.getId(), session.getUrl());

            // Create payment record
            Payment payment = new Payment();
            payment.setOrder(order);
            payment.setAmount(order.getTotal());
            payment.setStatus(PaymentStatus.PENDING);
            payment.setProviderRef(session.getId());
            paymentRepository.save(payment);

            return session.getUrl(); // Return the full checkout URL
        } catch (StripeException e) {
            log.error("Error creating Stripe checkout session", e);
            throw new RuntimeException("Failed to create payment session: " + e.getMessage());
        }
    }

    @Transactional
    public void handleCheckoutSessionCompleted(String sessionId) {
        try {
            log.info("Processing completed checkout session: {}", sessionId);
            
            Session session = Session.retrieve(sessionId);
            Long orderId = Long.parseLong(session.getMetadata().get("order_id"));
            
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
            
            // Update order status to PAID
            order.setStatus(OrderStatus.PAID);
            orderRepository.save(order);
            
            // Update payment status
            Payment payment = paymentRepository.findByProviderRef(sessionId)
                    .orElseThrow(() -> new RuntimeException("Payment not found for session: " + sessionId));
            payment.setStatus(PaymentStatus.PAID);
            paymentRepository.save(payment);
            
            log.info("Order {} payment completed successfully", orderId);
        } catch (Exception e) {
            log.error("Error handling completed checkout session", e);
            throw new RuntimeException("Failed to process payment completion: " + e.getMessage());
        }
    }

    @Transactional
    public void handlePaymentFailed(String sessionId, String failureMessage) {
        try {
            log.warn("Processing failed payment for session: {}", sessionId);
            
            Payment payment = paymentRepository.findByProviderRef(sessionId)
                    .orElse(null);
            
            if (payment != null) {
                payment.setStatus(PaymentStatus.FAILED);
                paymentRepository.save(payment);
                
                // Update order status
                Order order = payment.getOrder();
                order.setStatus(OrderStatus.CANCELLED);
                orderRepository.save(order);
                
                log.info("Order {} payment marked as failed", order.getId());
            }
        } catch (Exception e) {
            log.error("Error handling failed payment", e);
        }
    }
}
