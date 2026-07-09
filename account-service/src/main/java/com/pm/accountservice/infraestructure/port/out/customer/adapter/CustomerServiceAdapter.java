package com.pm.accountservice.infraestructure.port.out.customer.adapter;

import com.pm.accountservice.domain.model.exception.CustomerNotFoundException;
import com.pm.accountservice.domain.model.exception.CustomerServiceUnavailableException;
import com.pm.accountservice.domain.port.out.CustomerServicePort;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.UUID;

@Component
@AllArgsConstructor
public class CustomerServiceAdapter  implements CustomerServicePort {

    private final WebClient customersWebClient;
    private final CircuitBreakerRegistry circuitBreakerRegistry;


    @Override
    public Mono<Void> validateCustomerExists(UUID customerId) {

        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("customerService");

        return customersWebClient.get()
                .uri("/customers/{id}/exists", customerId)
                .retrieve()
                .onStatus( status -> status.equals(HttpStatus.NOT_FOUND),
                        _ -> Mono.error(new CustomerNotFoundException(customerId)))
                .toBodilessEntity()
                .then()
                .timeout(Duration.ofSeconds(10))
                .transformDeferred(CircuitBreakerOperator.of(circuitBreaker))
                .onErrorMap(
                        ex -> !(ex instanceof CustomerNotFoundException),
                        ex -> new CustomerServiceUnavailableException(customerId, ex)
                );

    }
}
