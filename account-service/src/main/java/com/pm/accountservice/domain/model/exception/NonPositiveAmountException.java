package com.pm.accountservice.domain.model.exception;

import java.math.BigDecimal;

public class NonPositiveAmountException extends RuntimeException {
    public NonPositiveAmountException(BigDecimal amount) {
        super("Non positive amount: " + amount);
    }
}
