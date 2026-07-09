package com.pm.accountservice.domain.model;

import com.pm.accountservice.domain.model.exception.NonPositiveAmountException;
import com.pm.accountservice.domain.model.exception.NotEnoughBalanceException;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public record Account (
        UUID id,
        String accountNumber,
        UUID customerId,
        AccountType type,
        Money balance,
        StatusAccount status
) {

    private static final int BANK_CODE = 1;

    public Account {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(accountNumber, "accountNumber must not be null");
        Objects.requireNonNull(customerId, "customerId must not be null");
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(balance, "balance must not be null");
        Objects.requireNonNull(status, "status must not be null");
    }

    public static Account createAccount(
            UUID customerId,
            AccountType type,
            Currency currency
    ){

        String accountNumber = "%03d%010d".formatted(BANK_CODE, Math.abs(new Random().nextLong() % 10_000_000_000L));

        return new Account(
                UUID.randomUUID(),
                accountNumber,
                customerId,
                type,
                new Money(BigDecimal.ZERO, currency),
                StatusAccount.ACTIVE
        );
    }

    public Account withDraw(Money toWithdraw) {
        validateMoneyToOperate(toWithdraw);

        if(balance.compareTo(toWithdraw) < 0) throw new NotEnoughBalanceException();

        Money newBalance = balance.subtract(toWithdraw);

        return new Account(
                id,
                accountNumber,
                customerId,
                type,
                newBalance,
                status
        );
    }

    public Account deposit(Money toDeposit) {

        validateMoneyToOperate(toDeposit);

        Money newBalance = balance.add(toDeposit);

        return new Account(
                id,
                accountNumber,
                customerId,
                type,
                newBalance,
                status
        );
    }

    private void validateMoneyToOperate(Money amount) {
        Money zero = new  Money(BigDecimal.ZERO, amount.currency());
        if(amount.compareTo(zero) <= 0) throw new NonPositiveAmountException(amount.amount());
    }
}
