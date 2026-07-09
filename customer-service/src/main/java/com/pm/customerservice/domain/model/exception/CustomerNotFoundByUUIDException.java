package com.pm.customerservice.domain.model.exception;

import java.util.UUID;

public class CustomerNotFoundByUUIDException extends RuntimeException {
    public CustomerNotFoundByUUIDException(UUID id) {
        super("Customer with id " + id + " not found");
    }
}
