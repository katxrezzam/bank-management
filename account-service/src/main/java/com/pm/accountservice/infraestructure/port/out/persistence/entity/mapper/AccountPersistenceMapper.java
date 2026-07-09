package com.pm.accountservice.infraestructure.port.out.persistence.entity.mapper;

import com.pm.accountservice.domain.model.*;
import com.pm.accountservice.infraestructure.port.out.persistence.entity.AccountEntity;

public class AccountPersistenceMapper {
    public static AccountEntity toEntity(Account account) {
        return AccountEntity.builder()
                .id(account.id())
                .accountNumber(account.accountNumber())
                .customerId(account.customerId())
                .type(account.type().name())
                .balance(account.balance().amount())
                .currency(account.balance().currency().name())
                .status(account.status().name())
                .build();
    }

    public static Account toDomain(AccountEntity entity) {
        return new Account(
                entity.getId(),
                entity.getAccountNumber(),
                entity.getCustomerId(),
                AccountType.valueOf(entity.getType()),
                new Money(
                        entity.getBalance(),
                        Currency.valueOf(entity.getCurrency())),
                StatusAccount.valueOf(entity.getStatus())

        );
    }
}
