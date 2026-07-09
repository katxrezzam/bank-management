package com.pm.accountservice.domain.port.out;

import com.pm.accountservice.domain.model.Account;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AccountRepositoryPort {
    Flux<Account> findByCustomerId(UUID customerId);
    Mono<Account> findById(UUID id);
    Mono<Account> insert(Account account);
    Mono<Account> update(Account account);
}
