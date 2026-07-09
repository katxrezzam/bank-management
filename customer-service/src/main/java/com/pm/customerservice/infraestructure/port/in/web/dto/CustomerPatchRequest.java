package com.pm.customerservice.infraestructure.port.in.web.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CustomerPatchRequest(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String address,
        LocalDate dateOfBirth,
        String documentNumber
) {
}
