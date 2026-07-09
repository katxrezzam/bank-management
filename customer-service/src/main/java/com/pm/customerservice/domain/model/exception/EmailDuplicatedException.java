package com.pm.customerservice.domain.model.exception;

public class EmailDuplicatedException extends RuntimeException {
    public EmailDuplicatedException(String message) {
        super("Email already exists: " + message);
    }
}
