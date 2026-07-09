package com.pm.accountservice.infraestructure.port.in.web.dto;

import com.pm.accountservice.domain.model.Currency;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MoneyRequest(
        @NotNull @Positive BigDecimal amount,
        @NotNull Currency currency
) {
}
