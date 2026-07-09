package com.pm.accountservice.application.service;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.model.AccountType;
import com.pm.accountservice.domain.model.Currency;
import com.pm.accountservice.domain.model.Money;
import com.pm.accountservice.domain.model.exception.AccountNotFoundException;
import com.pm.accountservice.domain.model.exception.DifferentCurrencyException;
import com.pm.accountservice.domain.model.exception.NotEnoughBalanceException;
import com.pm.accountservice.domain.port.out.AccountRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepositoryPort repository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void shouldCreateAccount() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        Mockito.when(repository.insert(account)).thenReturn(Mono.just(account));

        StepVerifier.create(accountService.create(account))
                .expectNext(account)
                .verifyComplete();
    }

    @Test
    void shouldFindAccount() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        UUID id = account.id();

        Mockito.when(repository.findById(id)).thenReturn(Mono.just(account));

        StepVerifier.create(accountService.findById(id))
                .expectNext(account)
                .verifyComplete();
    }

    @Test
    void shouldNotFindAccount() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        UUID id = account.id();

        Mockito.when(repository.findById(id)).thenReturn(Mono.empty());

        StepVerifier.create(accountService.findById(id))
                .expectError(AccountNotFoundException.class)
                .verify();
    }

    @Test
    void shouldToDeposit() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);
        Money toDeposit = new Money(
                new BigDecimal("5.0"), Currency.PEN
        );

        UUID id = account.id();

        Account expectedToDeposit = account.deposit(toDeposit);

        Mockito.when(repository.findById(id)).thenReturn(Mono.just(account));
        Mockito.when(repository.update(expectedToDeposit)).thenReturn(Mono.just(expectedToDeposit));



        StepVerifier.create(accountService.deposit(id,  toDeposit))
                .expectNext(expectedToDeposit)
                .verifyComplete();
    }


    @Test
    void shouldWithdraw() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);
        UUID id = account.id();

        Money toDeposit = new Money(
                new BigDecimal("10.0"), Currency.PEN
        );
        Account deposited = account.deposit(toDeposit);

        Money toWithdraw = new Money(
                new BigDecimal("5.0"), Currency.PEN
        );
        Account expectedToWithdrawn= deposited.withDraw(toWithdraw);

        Mockito.when(repository.findById(id)).thenReturn(Mono.just(deposited));
        Mockito.when(repository.update(expectedToWithdrawn)).thenReturn(Mono.just(expectedToWithdrawn));



        StepVerifier.create(accountService.withDraw(id,  toWithdraw))
                .expectNext(expectedToWithdrawn)
                .verifyComplete();
    }

    @Test
    void shouldThrowDifferentCurrencyExceptionWhenDeposit() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);
        Money toDeposit = new Money(
                new BigDecimal("5.0"), Currency.USD
        );

        UUID id = account.id();


        Mockito.when(repository.findById(id)).thenReturn(Mono.just(account));


        StepVerifier.create(accountService.deposit(id,  toDeposit))
                .expectError(DifferentCurrencyException.class)
                .verify();
    }

    @Test
    void shouldThrowDifferentCurrencyExceptionWhenWithdraw() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);
        Money toDeposit = new Money(
                new BigDecimal("5.0"), Currency.USD
        );

        UUID id = account.id();


        Mockito.when(repository.findById(id)).thenReturn(Mono.just(account));


        StepVerifier.create(accountService.withDraw(id,  toDeposit))
                .expectError(DifferentCurrencyException.class)
                .verify();
    }

    @Test
    void shouldThrowNotEnoughBalanceExceptionWhenWithdraw() {

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);
        Money toWithDraw = new Money(
                new BigDecimal("5.0"), Currency.PEN
        );

        UUID id = account.id();


        Mockito.when(repository.findById(id)).thenReturn(Mono.just(account));


        StepVerifier.create(accountService.withDraw(id,  toWithDraw))
                .expectError(NotEnoughBalanceException.class)
                .verify();
    }
}
