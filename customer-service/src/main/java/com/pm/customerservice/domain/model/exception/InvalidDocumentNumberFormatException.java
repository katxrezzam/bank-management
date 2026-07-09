package com.pm.customerservice.domain.model.exception;

public class InvalidDocumentNumberFormatException extends RuntimeException {
    public InvalidDocumentNumberFormatException(String message) {
        super("Invalid document number: " + message);
    }
}
