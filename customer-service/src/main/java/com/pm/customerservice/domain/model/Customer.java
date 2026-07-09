package com.pm.customerservice.domain.model;

import com.pm.customerservice.domain.model.exception.InvalidDocumentNumberFormatException;
import com.pm.customerservice.domain.model.exception.InvalidEmailFormatException;
import com.pm.customerservice.domain.model.exception.InvalidPhoneNumberFormatException;

import java.time.LocalDate;
import java.util.UUID;
import java.util.regex.Pattern;

public record Customer (
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String address,
        LocalDate dateOfBirth,
        String documentNumber
) {

    private static final Pattern DNI_PATTERN =
            Pattern.compile("^\\d{8}$");

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^9\\d{8}$");

    public Customer {
        if(!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidEmailFormatException(email);
        }
        if(!DNI_PATTERN.matcher(documentNumber).matches()) {
            throw new InvalidDocumentNumberFormatException(documentNumber);
        }
        if(!PHONE_PATTERN.matcher(phoneNumber).matches()) {
            throw new InvalidPhoneNumberFormatException(phoneNumber);
        }
    }

    public static Customer create(
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            String address,
            LocalDate dateOfBirth,
            String documentNumber
    ){
        return new Customer(
                UUID.randomUUID(),
                firstName,
                lastName,
                email,
                phoneNumber,
                address,
                dateOfBirth,
                documentNumber
        );
    }

    public static Customer update(
            UUID id,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            String address,
            LocalDate dateOfBirth,
            String documentNumber
    ){
        return new Customer(
                id,
                firstName,
                lastName,
                email,
                phoneNumber,
                address,
                dateOfBirth,
                documentNumber
        );
    }
}
