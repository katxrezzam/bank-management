package com.pm.customerservice.domain.model.exception;

public class CustomerNotFoundByDocumentNumberException extends RuntimeException {
    public CustomerNotFoundByDocumentNumberException(String message) {
        super("Customer with document" + message + " not found");
    }
}
