package com.pm.customerservice.domain.port.in.command;

import java.time.LocalDate;

public record CustomerPatchCommand(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String address,
        LocalDate dateOfBirth,
        String documentNumber
) {
}
