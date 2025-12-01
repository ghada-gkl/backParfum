package com.example.demo.dto;

import com.example.demo.domain.Order;
import com.example.demo.domain.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Long id;
    private UserDTO user;
    private OrderStatus status;
    private List<OrderItemDTO> items;
    private BigDecimal total;
    private String notes;
    private Instant createdAt;

    public static OrderDTO fromEntity(Order order) {
        return OrderDTO.builder()
                .id(order.getId())
                .user(order.getUser() != null ? UserDTO.fromEntity(order.getUser()) : null)
                .status(order.getStatus())
                .items(order.getItems() != null ? 
                    order.getItems().stream()
                        .map(OrderItemDTO::fromEntity)
                        .collect(Collectors.toList()) : null)
                .total(order.getTotal())
                .notes(order.getNotes())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
