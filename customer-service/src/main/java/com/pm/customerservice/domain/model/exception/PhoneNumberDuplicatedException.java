package com.pm.customerservice.domain.model.exception;

public class PhoneNumberDuplicatedException extends RuntimeException {
    public PhoneNumberDuplicatedException(String message) {
        super("Phone number already exists: " + message);
    }
}
