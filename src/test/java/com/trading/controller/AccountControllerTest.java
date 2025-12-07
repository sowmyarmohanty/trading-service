package com.trading.controller;

import com.trading.dto.DepositWithdrawRequest;
import com.trading.model.Account;
import com.trading.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    private Account account;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        account = new Account();
        account.setId(1L);
        account.setAccountNumber("ACC123");
        account.setBalance(BigDecimal.valueOf(1000));
    }

    @Test
    void createAccount() {
        Map<String, Object> request = new HashMap<>();
        request.put("userId", 1L);
        request.put("accountType", "SAVINGS");
        request.put("initialBalance", 1000);

        when(accountService.createAccount(anyLong(), any(), any())).thenReturn(Mono.just(account));

        StepVerifier.create(accountController.createAccount(request))
                .expectNextMatches(a -> a.getId().equals(1L) && a.getAccountNumber().equals("ACC123"))
                .verifyComplete();
    }

    @Test
    void getAccountById() {
        when(accountService.findById(1L)).thenReturn(Mono.just(account));

        StepVerifier.create(accountController.getAccountById(1L))
                .expectNextMatches(a -> a.getId().equals(1L))
                .verifyComplete();
    }

    @Test
    void getAccountsByUserId() {
        when(accountService.findByUserId(1L)).thenReturn(Flux.just(account));

        StepVerifier.create(accountController.getAccountsByUserId(1L))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    void getAccountByNumber() {
        when(accountService.findByAccountNumber("ACC123")).thenReturn(Mono.just(account));

        StepVerifier.create(accountController.getAccountByNumber("ACC123"))
                .expectNextMatches(a -> a.getAccountNumber().equals("ACC123"))
                .verifyComplete();
    }

    @Test
    void deposit() {
        DepositWithdrawRequest request = new DepositWithdrawRequest();
        request.setAmount(BigDecimal.valueOf(500));

        when(accountService.deposit(1L, BigDecimal.valueOf(500))).thenReturn(Mono.just(account));

        StepVerifier.create(accountController.deposit(1L, request))
                .expectNext(account)
                .verifyComplete();
    }

    @Test
    void withdraw() {
        DepositWithdrawRequest request = new DepositWithdrawRequest();
        request.setAmount(BigDecimal.valueOf(200));

        when(accountService.withdraw(1L, BigDecimal.valueOf(200))).thenReturn(Mono.just(account));

        StepVerifier.create(accountController.withdraw(1L, request))
                .expectNext(account)
                .verifyComplete();
    }
}
