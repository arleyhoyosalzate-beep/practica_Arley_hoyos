package com.acme.challenge.product;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        String category,
        BigDecimal unitPrice,
        int stock
) {
    static ProductResponse from(ProductEntity product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getUnitPrice(),
                product.getStock()
        );
    }
}
