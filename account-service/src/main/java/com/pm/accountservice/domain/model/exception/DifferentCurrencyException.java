package com.pm.accountservice.domain.model.exception;

import com.pm.accountservice.domain.model.Currency;

public class DifferentCurrencyException extends RuntimeException {
    public DifferentCurrencyException(Currency from, Currency to) {
        super("Different currency values: " + from + " to " + to);
    }
}
