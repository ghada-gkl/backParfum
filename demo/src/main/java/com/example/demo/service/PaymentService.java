package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment createPayment(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow();
        if(order.getPayment()!=null) return order.getPayment();
        Payment p = Payment.builder()
                .order(order)
                .status(PaymentStatus.PENDING)
                .amount(order.getTotal())
                .providerRef(null)
                .build();
        p = paymentRepository.save(p);
        order.setPayment(p);
        return p;
    }

    public Payment markPaid(Long paymentId){
        Payment p = paymentRepository.findById(paymentId).orElseThrow();
        p.setStatus(PaymentStatus.PAID);
        p.setProviderRef("SIMULATED-"+paymentId);
        Order order = p.getOrder();
        order.setStatus(OrderStatus.PAID);
        return paymentRepository.save(p);
    }
}
<<<<<<< HEAD

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
