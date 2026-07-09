package com.pm.accountservice.infraestructure.port.out.persistence.adapter;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.port.out.AccountRepositoryPort;
import com.pm.accountservice.infraestructure.port.out.persistence.entity.AccountEntity;
import com.pm.accountservice.infraestructure.port.out.persistence.entity.mapper.AccountPersistenceMapper;
import com.pm.accountservice.infraestructure.port.out.persistence.repository.R2dbcAccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
@AllArgsConstructor
public class AccountRepositoryAdapter implements AccountRepositoryPort {

    private final R2dbcAccountRepository repository;

    @Override
    public Flux<Account> findByCustomerId(UUID customerId) {
        return repository.findByCustomerId(customerId).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Account> findById(UUID id) {
        return repository.findById(id).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Account> insert(Account account) {

        AccountEntity entity = AccountPersistenceMapper.toEntity(account);
        entity.setNewAccount(true);

        return repository.save(entity)
                .map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Account> update(Account account) {
        AccountEntity entity = AccountPersistenceMapper.toEntity(account);
        entity.setNewAccount(false);

        return repository.save(entity)
                .map(AccountPersistenceMapper::toDomain);
    }
}
