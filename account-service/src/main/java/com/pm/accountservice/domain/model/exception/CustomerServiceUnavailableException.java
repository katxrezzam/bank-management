package com.pm.accountservice.domain.model.exception;

import java.util.UUID;

public class CustomerServiceUnavailableException extends RuntimeException {
    public CustomerServiceUnavailableException(UUID customerId, Throwable cause) {
        super("Could not validate customer " + customerId, cause);
    }
}
