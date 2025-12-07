package com.trading.controller;

import com.trading.model.MarketData;
import com.trading.model.Stock;
import com.trading.service.MarketDataService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class MarketDataControllerTest {

    @Mock
    private MarketDataService marketDataService;

    @InjectMocks
    private MarketDataController marketDataController;

    private Stock stock;
    private MarketData marketData;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        stock = new Stock();
        stock.setId(1L);
        stock.setSymbol("AAPL");

        marketData = new MarketData();
        marketData.setId(1L);
        marketData.setStockId(1L);
    }

    @Test
    void getAllStocks() {
        when(marketDataService.getAllStocks()).thenReturn(Flux.just(stock));

        StepVerifier.create(marketDataController.getAllStocks())
                .expectNext(stock)
                .verifyComplete();
    }

    @Test
    void getStockById() {
        when(marketDataService.getStockById(1L)).thenReturn(Mono.just(stock));

        StepVerifier.create(marketDataController.getStockById(1L))
                .expectNext(stock)
                .verifyComplete();
    }

    @Test
    void getStockBySymbol() {
        when(marketDataService.getStockBySymbol(anyString())).thenReturn(Mono.just(stock));

        StepVerifier.create(marketDataController.getStockBySymbol("AAPL"))
                .expectNext(stock)
                .verifyComplete();
    }

    @Test
    void getStocksBySector() {
        when(marketDataService.getStocksBySector(anyString())).thenReturn(Flux.just(stock));

        StepVerifier.create(marketDataController.getStocksBySector("TECH"))
                .expectNext(stock)
                .verifyComplete();
    }

    @Test
    void getMarketData() {
        when(marketDataService.getMarketDataForStock(anyLong())).thenReturn(Flux.just(marketData));

        StepVerifier.create(marketDataController.getMarketData(1L))
                .expectNext(marketData)
                .verifyComplete();
    }

    @Test
    void getLatestMarketData() {
        when(marketDataService.getLatestMarketData(anyLong())).thenReturn(Mono.just(marketData));

        StepVerifier.create(marketDataController.getLatestMarketData(1L))
                .expectNext(marketData)
                .verifyComplete();
    }

    @Test
    void streamStockPrices() {
        when(marketDataService.streamPriceUpdates(anyLong())).thenReturn(Flux.just(stock));

        StepVerifier.create(marketDataController.streamStockPrices(1L))
                .expectNext(stock)
                .verifyComplete();
    }

    @Test
    void streamAllPrices() {
        when(marketDataService.streamAllPrices()).thenReturn(Flux.just(stock));

        StepVerifier.create(marketDataController.streamAllPrices())
                .expectNext(stock)
                .verifyComplete();
    }
}
