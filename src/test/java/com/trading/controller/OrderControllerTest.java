package com.trading.controller;

import com.trading.dto.CreateOrderRequest;
import com.trading.model.Order;
import com.trading.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order();
        order.setId(1L);
    }

    @Test
    void placeOrder() {
        CreateOrderRequest request = new CreateOrderRequest();
        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(Mono.just(order));

        StepVerifier.create(orderController.placeOrder(request))
                .expectNext(order)
                .verifyComplete();
    }

    @Test
    void getOrderById() {
        when(orderService.findById(1L)).thenReturn(Mono.just(order));

        StepVerifier.create(orderController.getOrderById(1L))
                .expectNext(order)
                .verifyComplete();
    }

    @Test
    void getOrdersByAccountId() {
        when(orderService.findByAccountId(anyLong())).thenReturn(Flux.just(order));

        StepVerifier.create(orderController.getOrdersByAccountId(1L))
                .expectNext(order)
                .verifyComplete();
    }

    @Test
    void getOrdersByStatus() {
        when(orderService.findByStatus(anyString())).thenReturn(Flux.just(order));

        StepVerifier.create(orderController.getOrdersByStatus("OPEN"))
                .expectNext(order)
                .verifyComplete();
    }

    @Test
    void cancelOrder() {
        when(orderService.cancelOrder(anyLong())).thenReturn(Mono.just(order));

        StepVerifier.create(orderController.cancelOrder(1L))
                .expectNext(order)
                .verifyComplete();
    }
}
