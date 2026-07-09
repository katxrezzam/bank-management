package com.pm.accountservice.domain.model.exception;

import java.util.UUID;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(UUID message) {
        super("Account not found: " + message);
    }
}
