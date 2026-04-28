package com.acme.challenge.order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(
        Long id,
        Instant createdAt,
        List<OrderLineResponse> items,
        BigDecimal total
) {
    static OrderResponse from(OrderEntity order) {
        return new OrderResponse(
                order.getId(),
                order.getCreatedAt(),
                order.getItems().stream().map(OrderLineResponse::from).toList(),
                order.getTotal()
        );
    }
}
