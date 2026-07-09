package com.pm.accountservice.domain.model;

import com.pm.accountservice.domain.model.exception.DifferentCurrencyException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money (
        BigDecimal amount,
        Currency currency
) {
    public Money {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(currency, "Currency must not be null");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    private static final BigDecimal USD_TO_PEN = new BigDecimal("3.41");
    private static final BigDecimal PEN_TO_USD = new BigDecimal("0.29");


    //SE QUEDA MIENTRAS SE LE REALIZAR ALGU SERVICO DE CAMBIO DE MONEDA
    public BigDecimal convertCurrency(Currency toChange) {

        if(currency.equals(toChange)) return amount;

        return switch (currency) {
            case USD -> amount.multiply(USD_TO_PEN);
            case PEN -> amount.multiply(PEN_TO_USD);
        };
    }

    public boolean hasDifferentCurrency(Currency toCompare) {
        return !currency.equals(toCompare);
    }

    public Money add(Money money) {
        requireSameCurrency(money);
        return new Money(amount.add(money.amount()), currency);
    }

    public Money subtract(Money money) {
        requireSameCurrency(money);
        return new Money(amount.subtract(money.amount()), currency);
    }

    public int compareTo(Money money) {
        requireSameCurrency(money);
        return amount.compareTo(money.amount());
    }

    private void requireSameCurrency(Money money) {
        if (hasDifferentCurrency(money.currency)) {
            throw new DifferentCurrencyException(currency, money.currency);
        }
    }


}
