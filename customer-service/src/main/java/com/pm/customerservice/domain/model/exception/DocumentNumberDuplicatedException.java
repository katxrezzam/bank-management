package com.pm.customerservice.domain.model.exception;

public class DocumentNumberDuplicatedException extends RuntimeException {
    public DocumentNumberDuplicatedException(String message) {
        super("Document number already exists: " + message);
    }
}
