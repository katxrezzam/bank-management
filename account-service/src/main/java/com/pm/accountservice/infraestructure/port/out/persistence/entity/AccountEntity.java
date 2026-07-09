package com.pm.accountservice.infraestructure.port.out.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Table("account")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountEntity implements Persistable<UUID> {
    @Id
    private UUID id;

    @Column("account_number")
    private String accountNumber;

    @Column("customer_id")
    private UUID customerId;

    private String type;

    private BigDecimal balance;
    private String currency;

    private String status;

    @Transient
    private boolean newAccount;

    @Override
    public boolean isNew() {
        return newAccount;
    }
}
