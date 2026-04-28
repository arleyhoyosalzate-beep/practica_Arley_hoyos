package com.acme.challenge.order;

import com.acme.challenge.exception.BusinessException;
import com.acme.challenge.product.ProductEntity;
import com.acme.challenge.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        validateRequest(request);

        Map<Long, Integer> requestedQuantitiesByProduct = groupRequestedQuantities(request.items());
        Map<Long, ProductEntity> productsById = findAndValidateProducts(requestedQuantitiesByProduct);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItemEntity> orderItems = new ArrayList<>();

        for (OrderItemRequest item : request.items()) {
            ProductEntity product = productsById.get(item.productId());
            BigDecimal subtotal = product.getUnitPrice().multiply(BigDecimal.valueOf(item.quantity()));

            orderItems.add(new OrderItemEntity(
                    product.getId(),
                    product.getName(),
                    item.quantity(),
                    product.getUnitPrice(),
                    subtotal
            ));

            total = total.add(subtotal);
        }

        requestedQuantitiesByProduct.forEach((productId, quantity) -> productsById.get(productId).decreaseStock(quantity));

        OrderEntity order = new OrderEntity(Instant.now(), total);
        orderItems.forEach(order::addItem);

        return OrderResponse.from(orderRepository.save(order));
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findAll()
                .stream()
                .map(OrderResponse::from)
                .toList();
    }

    private void validateRequest(CreateOrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            throw new BusinessException("Order must contain at least one item");
        }
    }

    private Map<Long, Integer> groupRequestedQuantities(List<OrderItemRequest> items) {
        Map<Long, Integer> requestedQuantitiesByProduct = new LinkedHashMap<>();

        for (OrderItemRequest item : items) {
            if (item.productId() == null) {
                throw new BusinessException("Product id is required");
            }

            if (item.quantity() == null || item.quantity() <= 0) {
                throw new BusinessException("Quantity must be greater than zero");
            }

            requestedQuantitiesByProduct.merge(item.productId(), item.quantity(), Integer::sum);
        }

        return requestedQuantitiesByProduct;
    }

    private Map<Long, ProductEntity> findAndValidateProducts(Map<Long, Integer> requestedQuantitiesByProduct) {
        Map<Long, ProductEntity> productsById = new LinkedHashMap<>();

        requestedQuantitiesByProduct.forEach((productId, requestedQuantity) -> {
            ProductEntity product = productRepository.findById(productId)
                    .orElseThrow(() -> new BusinessException("Product not found: " + productId));

            if (requestedQuantity > product.getStock()) {
                throw new BusinessException("Insufficient stock for product " + product.getName());
            }

            productsById.put(productId, product);
        });

        return productsById;
    }
}
