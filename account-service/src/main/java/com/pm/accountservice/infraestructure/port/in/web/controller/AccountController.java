package com.pm.accountservice.infraestructure.port.in.web.controller;

import com.pm.accountservice.domain.model.Account;
import com.pm.accountservice.domain.model.Money;
import com.pm.accountservice.domain.port.in.AccountUseCase;
import com.pm.accountservice.infraestructure.port.in.web.dto.AccountRequest;
import com.pm.accountservice.infraestructure.port.in.web.dto.AccountResponse;
import com.pm.accountservice.infraestructure.port.in.web.dto.MoneyRequest;
import com.pm.accountservice.infraestructure.port.in.web.mapper.AccountWebMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("accounts")
@AllArgsConstructor
public class AccountController {

    private final AccountUseCase accountUseCase;

    @PostMapping
    public Mono<ResponseEntity<AccountResponse>> create(@Valid @RequestBody AccountRequest accountRequest) {
        return accountUseCase.create(
                Account.createAccount(accountRequest.customerId(), accountRequest.type(), accountRequest.currency())
        ).map(account -> ResponseEntity.status(HttpStatus.CREATED).body(
                AccountWebMapper.toAccountResponse(account)
        ));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<AccountResponse>> findById(@PathVariable UUID id) {
        return accountUseCase.findById(id)
                .map(account-> ResponseEntity.ok().body(AccountWebMapper.toAccountResponse(account)));
    }

    @GetMapping("/customer/{id}")
    public Mono<ResponseEntity<List<AccountResponse>>> findByCustomerId(@PathVariable UUID id) {
        return accountUseCase.findByCustomerId(id).map(AccountWebMapper::toAccountResponse).collect(Collectors.toList())
                .map(ResponseEntity::ok);
    }

    @PostMapping("/{id}/deposit")
    public Mono<ResponseEntity<AccountResponse>> deposit(@PathVariable UUID id, @Valid @RequestBody MoneyRequest moneyRequest) {

        Money money = new Money(moneyRequest.amount(), moneyRequest.currency());

        return accountUseCase.deposit(id, money).map(account -> ResponseEntity.ok().body(AccountWebMapper.toAccountResponse(account)));
    }
    @PostMapping("/{id}/withDraw")
    public Mono<ResponseEntity<AccountResponse>> withDraw(@PathVariable UUID id, @Valid @RequestBody MoneyRequest moneyRequest) {

        Money money = new Money(moneyRequest.amount(), moneyRequest.currency());

        return accountUseCase.withDraw(id, money).map(account -> ResponseEntity.ok().body(AccountWebMapper.toAccountResponse(account)));
    }
}
