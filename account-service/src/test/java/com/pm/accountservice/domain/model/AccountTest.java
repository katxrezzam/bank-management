package com.pm.accountservice.domain.model;

import com.pm.accountservice.domain.model.exception.NonPositiveAmountException;
import com.pm.accountservice.domain.model.exception.NotEnoughBalanceException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

public class AccountTest {

    @Test
    void shouldWithDrawEqualsZero(){

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        Account deposited = account.deposit(
                new Money(new BigDecimal("15.0"), Currency.PEN)
        );


        Account expectedWithDrawn = deposited.withDraw(new Money(new BigDecimal("15.0"), Currency.PEN));

        Assertions.assertEquals(account, expectedWithDrawn);
    }

    @Test
    void shouldWithDraw(){

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        Account deposited = account.deposit(
                new Money(new BigDecimal("20.0"), Currency.PEN)
        );


        Account expectedWithDrawn = deposited.withDraw(new Money(new BigDecimal("15.0"), Currency.PEN));

        Assertions.assertEquals(new BigDecimal("5.00"), expectedWithDrawn.balance().amount());
    }

    @Test
    void shouldWithDeposit(){

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        Account deposited = account.deposit(
                new Money(new BigDecimal("20.0"), Currency.PEN)
        );

        Assertions.assertEquals(new BigDecimal("20.00"), deposited.balance().amount());
    }

    @Test
    void shouldThrowNotEnoughBalanceException(){

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);


        Assertions.assertThrows(
                NotEnoughBalanceException.class, () -> account.withDraw(new Money(new BigDecimal("15.0"), Currency.PEN))
        );
    }

    @Test
    void shouldThrowNonPositiveAmountExceptionWhenWithdraw(){

        Account account = Account.createAccount(UUID.randomUUID(), AccountType.CHECKING, Currency.PEN);

        Assertions.assertThrows(
                NonPositiveAmountException.class, () -> account.withDraw(new Money(new BigDecimal("-15.0"), Currency.PEN))
        );
    }
}
