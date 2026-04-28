package com.acme.challenge.order;

import java.math.BigDecimal;

public record OrderLineResponse(
        Long productId,
        String productName,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
    static OrderLineResponse from(OrderItemEntity item) {
        return new OrderLineResponse(
                item.getProductId(),
                item.getProductName(),
                item.getQuantity(),
                item.getUnitPrice(),
                item.getSubtotal()
        );
    }
}
