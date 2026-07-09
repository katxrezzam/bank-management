package com.pm.accountservice.infraestructure.port.in.web.dto;

import com.pm.accountservice.domain.model.AccountType;
import com.pm.accountservice.domain.model.Currency;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record AccountRequest(
        @NotNull UUID customerId,
        @NotNull AccountType type,
        @NotNull Currency currency
) {
}
