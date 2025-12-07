package com.trading.controller;

import com.trading.dto.HoldingDetail;
import com.trading.dto.PortfolioSummary;
import com.trading.model.PortfolioHolding;
import com.trading.service.PortfolioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

class PortfolioControllerTest {

    @Mock
    private PortfolioService portfolioService;

    @InjectMocks
    private PortfolioController portfolioController;

    private PortfolioHolding holding;
    private HoldingDetail holdingDetail;
    private PortfolioSummary summary;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        holding = new PortfolioHolding();
        holding.setId(1L);

        holdingDetail = new HoldingDetail(1L, "AAPL", "Apple", 10,
                BigDecimal.TEN, BigDecimal.TEN, BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ONE);
        summary = new PortfolioSummary(1L, "ACC1", BigDecimal.TEN, BigDecimal.ONE,
                BigDecimal.ONE, BigDecimal.ONE, 1);
    }

    @Test
    void getPortfolioHoldings() {
        when(portfolioService.getHoldings(anyLong())).thenReturn(Flux.just(holding));

        StepVerifier.create(portfolioController.getPortfolioHoldings(1L))
                .expectNext(holding)
                .verifyComplete();
    }

    @Test
    void getHoldingDetails() {
        when(portfolioService.getHoldingDetails(anyLong())).thenReturn(Flux.just(holdingDetail));

        StepVerifier.create(portfolioController.getHoldingDetails(1L))
                .expectNext(holdingDetail)
                .verifyComplete();
    }

    @Test
    void getPortfolioSummary() {
        when(portfolioService.getPortfolioSummary(anyLong())).thenReturn(Mono.just(summary));

        StepVerifier.create(portfolioController.getPortfolioSummary(1L))
                .expectNext(summary)
                .verifyComplete();
    }
}
