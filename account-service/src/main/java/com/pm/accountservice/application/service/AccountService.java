package com.pm.accountservice.application.service;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.model.Money;
import com.pm.accountservice.domain.model.exception.AccountNotFoundException;
import com.pm.accountservice.domain.port.in.AccountUseCase;
import com.pm.accountservice.domain.port.out.AccountRepositoryPort;
import com.pm.accountservice.domain.port.out.CustomerServicePort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@AllArgsConstructor
public class AccountService implements AccountUseCase {

    private final AccountRepositoryPort accountRepositoryPort;
    private final CustomerServicePort customerServicePort;

    @Override
    public Mono<Account> create(Account account) {
        return customerServicePort.validateCustomerExists(account.customerId()).then(accountRepositoryPort.insert(account));
    }

    @Override
    public Mono<Account> findById(UUID id) {
        return accountRepositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new AccountNotFoundException(id)));
    }

    @Override
    public Flux<Account> findByCustomerId(UUID customerId) {
        return accountRepositoryPort.findByCustomerId(customerId);
    }

    @Override
    public Mono<Account> deposit(UUID id, Money money) {
        return accountRepositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new AccountNotFoundException(id)))
                .flatMap(account -> accountRepositoryPort.update(account.deposit(money)));
    }

    @Override
    public Mono<Account> withDraw(UUID id, Money money) {
        return accountRepositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new AccountNotFoundException(id)))
                .flatMap(account -> accountRepositoryPort.update(account.withDraw(money)));
    }
}
