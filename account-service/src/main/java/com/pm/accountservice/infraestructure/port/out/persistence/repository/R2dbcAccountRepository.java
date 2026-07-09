package com.pm.accountservice.infraestructure.port.out.persistence.repository;

import com.pm.accountservice.infraestructure.port.out.persistence.entity.AccountEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface R2dbcAccountRepository extends R2dbcRepository<AccountEntity, UUID> {
    Flux<AccountEntity> findByCustomerId(UUID customerId);

}
