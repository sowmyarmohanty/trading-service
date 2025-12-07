package com.trading.controller;

import com.trading.model.Trade;
import com.trading.service.TradeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

class TradeControllerTest {

    @Mock
    private TradeService tradeService;

    @InjectMocks
    private TradeController tradeController;

    private Trade trade;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        trade = new Trade();
        trade.setId(1L);
    }

    @Test
    void getTradeById() {
        when(tradeService.findById(1L)).thenReturn(Mono.just(trade));

        StepVerifier.create(tradeController.getTradeById(1L))
                .expectNext(trade)
                .verifyComplete();
    }

    @Test
    void getTradesByStockId() {
        when(tradeService.findByStockId(anyLong())).thenReturn(Flux.just(trade));

        StepVerifier.create(tradeController.getTradesByStockId(1L))
            .expectNext(trade)
            .verifyComplete();
    }

    @Test
    void getRecentTrades() {
        when(tradeService.findRecentTrades(anyInt())).thenReturn(Flux.just(trade));

        StepVerifier.create(tradeController.getRecentTrades(10))
            .expectNext(trade)
            .verifyComplete();
    }

    @Test
    void executeTrade() {
        Map<String, Long> request = new HashMap<>();
        request.put("buyOrderId", 1L);
        request.put("sellOrderId", 2L);

        when(tradeService.executeTrade(anyLong(), anyLong())).thenReturn(Mono.just(trade));

        StepVerifier.create(tradeController.executeTrade(request))
            .expectNext(trade)
            .verifyComplete();
    }

    @Test
    void matchOrders() {
        when(tradeService.matchOrders(anyLong())).thenReturn(Flux.just(trade));

        StepVerifier.create(tradeController.matchOrders(1L))
            .expectNext(trade)
            .verifyComplete();
    }
}
