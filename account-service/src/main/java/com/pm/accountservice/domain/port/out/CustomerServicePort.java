package com.pm.accountservice.domain.port.out;

import reactor.core.publisher.Mono;

import java.util.UUID;

public interface CustomerServicePort {
    Mono<Void> validateCustomerExists(UUID customerId);
}
