package com.pm.accountservice.infraestructure.port.in.web.mapper;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.model.Money;
import com.pm.accountservice.infraestructure.port.in.web.dto.AccountResponse;
import com.pm.accountservice.infraestructure.port.in.web.dto.MoneyRequest;

public class AccountWebMapper {

    public static AccountResponse toAccountResponse(Account account) {
        return AccountResponse.builder().id(account.id()).accountNumber(account.accountNumber()).customerId(account.customerId()).type(account.type()).balance(account.balance()).status(account.status()).build();
    }

    public static Money toMoney(MoneyRequest request) {
        return new Money(request.amount(), request.currency());
    }
}
