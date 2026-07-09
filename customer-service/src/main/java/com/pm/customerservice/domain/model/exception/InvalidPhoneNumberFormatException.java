package com.pm.customerservice.domain.model.exception;

public class InvalidPhoneNumberFormatException extends RuntimeException {
    public InvalidPhoneNumberFormatException(String message) {
        super("Invalid Phone Format: " + message);
    }
}
