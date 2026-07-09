package com.pm.accountservice.infraestructure.port.in.web.dto;

import com.pm.accountservice.domain.model.AccountType;
import com.pm.accountservice.domain.model.Money;
import com.pm.accountservice.domain.model.StatusAccount;
import lombok.Builder;

import java.util.UUID;

@Builder
public record AccountResponse(
        UUID id,
        String accountNumber,
        UUID customerId,
        AccountType type,
        Money balance,
        StatusAccount status
) {
}
