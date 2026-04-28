package com.acme.challenge.product;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findProducts(String search) {
        List<ProductEntity> products = isBlank(search)
                ? productRepository.findAll()
                : productRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(search.trim(), search.trim());

        return products.stream()
                .map(ProductResponse::from)
                .toList();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
