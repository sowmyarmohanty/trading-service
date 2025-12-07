package com.trading.controller;

import com.trading.dto.CreateOrderRequest;
import com.trading.dto.DepositWithdrawRequest;
import com.trading.model.Account;
import com.trading.model.Order;
import com.trading.model.PortfolioHolding;
import com.trading.model.Trade;
import com.trading.model.User;
import com.trading.model.WatchlistItem;
import com.trading.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

class TradingExceptionTestControllerTest {

    @Mock
    private UserService userService;
    @Mock
    private AccountService accountService;
    @Mock
    private OrderService orderService;
    @Mock
    private TradeService tradeService;
    @Mock
    private PortfolioService portfolioService;
    @Mock
    private WatchlistService watchlistService;

    @InjectMocks
    private TradingExceptionTestController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDuplicateUserRegistration() {
        when(userService.registerUser(anyString(), anyString(), anyString()))
                .thenReturn(Mono.just(new User()));

        StepVerifier.create(controller.testDuplicateUserRegistration())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testInsufficientBalance() {
        when(accountService.withdraw(eq(1L), any(BigDecimal.class)))
                .thenReturn(Mono.just(new Account()));

        StepVerifier.create(controller.testInsufficientBalance())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testAccountNotFoundTriggersError() {
        when(accountService.findById(99999L)).thenReturn(Mono.empty());

        StepVerifier.create(controller.testAccountNotFound())
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void testInactiveAccountOperationSwitchesToError() {
        when(accountService.findById(99999L)).thenReturn(Mono.empty());

        StepVerifier.create(controller.testInactiveAccountOperation())
                .expectError(IllegalStateException.class)
                .verify();
    }

    @Test
    void testOrderInsufficientBalance() {
        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testOrderInsufficientBalance())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testOrderInvalidStock() {
        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testOrderInvalidStock())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testOrderInvalidAccount() {
        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testOrderInvalidAccount())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testLimitOrderWithoutPrice() {
        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testLimitOrderWithoutPrice())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testCancelExecutedOrder() {
        when(orderService.cancelOrder(eq(11L))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testCancelExecutedOrder())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testCancelCancelledOrder() {
        when(orderService.cancelOrder(eq(21L))).thenReturn(Mono.just(new Order()));

        StepVerifier.create(controller.testCancelCancelledOrder())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testSellInsufficientHoldings() {
        when(portfolioService.updateHoldingAfterSell(anyLong(), anyLong(), anyInt(), any(BigDecimal.class)))
                .thenReturn(Mono.just(new PortfolioHolding()));

        StepVerifier.create(controller.testSellInsufficientHoldings())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testWatchlistInvalidStock() {
        when(watchlistService.addStockToWatchlist(eq(1L), eq(99999L))).thenReturn(Mono.just(new WatchlistItem()));

        StepVerifier.create(controller.testWatchlistInvalidStock())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testInvalidWatchlist() {
        when(watchlistService.addStockToWatchlist(eq(99999L), eq(1L))).thenReturn(Mono.just(new WatchlistItem()));

        StepVerifier.create(controller.testInvalidWatchlist())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void testTradeMismatchedStocks() {
        when(tradeService.executeTrade(eq(1L), eq(3L))).thenReturn(Mono.just(new Trade()));

        StepVerifier.create(controller.testTradeMismatchedStocks())
                .expectNextMatches(map -> "unexpected".equals(map.get("status")))
                .verifyComplete();
    }

    @Test
    void listTradingExceptionEndpoints() {
        StepVerifier.create(controller.listTradingExceptionEndpoints())
                .expectNextMatches(map -> map.containsKey("GET /api/test/trading-exceptions/duplicate-user"))
                .verifyComplete();
    }

    @Test
    void health() {
        StepVerifier.create(controller.health())
                .expectNextMatches(map -> "OK".equals(map.get("status")))
                .verifyComplete();
    }
}
