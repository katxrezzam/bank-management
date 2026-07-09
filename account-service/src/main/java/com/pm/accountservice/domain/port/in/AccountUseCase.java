package com.pm.accountservice.domain.port.in;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.model.Money;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AccountUseCase {
    Mono<Account> create(Account account);
    Mono<Account> findById(UUID id);
    Flux<Account> findByCustomerId(UUID customerId);
    Mono<Account> deposit(UUID id, Money money);
    Mono<Account> withDraw(UUID id, Money money);
}
