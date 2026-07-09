package com.pm.customerservice.domain.model.exception;

public class CustomerNotFoundByEmail extends RuntimeException {
    public CustomerNotFoundByEmail(String message) {
        super("Customer with email" + message + " not found");
    }
}
