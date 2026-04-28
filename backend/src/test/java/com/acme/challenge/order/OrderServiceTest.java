package com.acme.challenge.order;

import com.acme.challenge.product.ProductEntity;
import com.acme.challenge.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldCreateOrderCalculateTotalAndDecreaseStock() {
        CreateOrderRequest request = new CreateOrderRequest(List.of(new OrderItemRequest(1L, 2)));

        OrderResponse order = orderService.createOrder(request);

        ProductEntity product = productRepository.findById(1L).orElseThrow();

        assertThat(order.id()).isNotNull();
        assertThat(order.total()).isEqualByComparingTo("37.00");
        assertThat(order.items()).hasSize(1);
        assertThat(order.items().get(0).subtotal()).isEqualByComparingTo("37.00");
        assertThat(product.getStock()).isEqualTo(10);
    }
}
