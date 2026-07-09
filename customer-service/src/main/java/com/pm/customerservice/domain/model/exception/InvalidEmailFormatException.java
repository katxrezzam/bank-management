package com.pm.customerservice.domain.model.exception;

public class InvalidEmailFormatException extends RuntimeException {
    public InvalidEmailFormatException(String message) {
        super("Invalid email format: " + message);
    }
}
