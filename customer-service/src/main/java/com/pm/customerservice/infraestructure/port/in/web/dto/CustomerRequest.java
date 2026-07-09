package com.pm.customerservice.infraestructure.port.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CustomerRequest (
        @NotBlank
        String firstName,
        @NotBlank
        String lastName,
        @NotBlank
        String email,
        @NotBlank
        String phoneNumber,
        @NotBlank
        String address,
        @NotNull
        LocalDate dateOfBirth,
        @NotBlank
        String documentNumber
) {

}
