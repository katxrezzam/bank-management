package com.pm.accountservice.infraestructure.port.in.web.exception;

import com.pm.accountservice.domain.model.exception.*;
import com.pm.accountservice.infraestructure.port.in.web.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(AccountNotFoundException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, Map.of("id", ex.getMessage()), request);
    }

    @ExceptionHandler(DifferentCurrencyException.class)
    public ResponseEntity<ErrorResponse> handleDifferentCurrency(DifferentCurrencyException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("currency", ex.getMessage()), request);
    }

    @ExceptionHandler(NonPositiveAmountException.class)
    public ResponseEntity<ErrorResponse> handleNonPositiveAmount(NonPositiveAmountException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("amount", ex.getMessage()), request);
    }

    @ExceptionHandler(NotEnoughBalanceException.class)
    public ResponseEntity<ErrorResponse> handleNotEnoughBalance(NotEnoughBalanceException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.CONFLICT, Map.of("balance", ex.getMessage()), request);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponse> handleValidation(WebExchangeBindException ex, ServerHttpRequest request) {
        Map<String, String> errors = ex.getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        fieldError -> fieldError.getDefaultMessage() == null ? "Invalid value" : fieldError.getDefaultMessage(),
                        (existingMessage, _) -> existingMessage
                ));
        return buildResponse(HttpStatus.BAD_REQUEST, errors, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex, ServerHttpRequest request) {
        log.error("Unhandled exception on {}", request.getPath(), ex);
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, Map.of("error", "Unexpected error"), request);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCustomerNotFound(CustomerNotFoundException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("customerId", ex.getMessage()), request);
    }

    @ExceptionHandler(CustomerServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleCustomerServiceUnavailable(CustomerServiceUnavailableException ex, ServerHttpRequest request) {
        return buildResponse(HttpStatus.SERVICE_UNAVAILABLE, Map.of("customerId", ex.getMessage()), request);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, Map<String, String> errors, ServerHttpRequest request) {
        ErrorResponse body = new ErrorResponse(
                status.value(),
                errors,
                request.getURI().getPath(),
                Instant.now()
        );
        return ResponseEntity.status(status).body(body);
    }
}
