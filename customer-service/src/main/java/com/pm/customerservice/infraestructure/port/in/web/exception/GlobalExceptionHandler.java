package com.pm.customerservice.infraestructure.port.in.web.exception;

import com.pm.customerservice.domain.model.exception.CustomerNotFoundByDocumentNumberException;
import com.pm.customerservice.domain.model.exception.CustomerNotFoundByEmail;
import com.pm.customerservice.domain.model.exception.CustomerNotFoundByUUIDException;
import com.pm.customerservice.domain.model.exception.DocumentNumberDuplicatedException;
import com.pm.customerservice.domain.model.exception.EmailDuplicatedException;
import com.pm.customerservice.domain.model.exception.InvalidDocumentNumberFormatException;
import com.pm.customerservice.domain.model.exception.InvalidEmailFormatException;
import com.pm.customerservice.domain.model.exception.InvalidPhoneNumberFormatException;
import com.pm.customerservice.domain.model.exception.PhoneNumberDuplicatedException;
import com.pm.customerservice.infraestructure.port.in.web.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundByUUIDException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundById(CustomerNotFoundByUUIDException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, Map.of("id", ex.getMessage()), request);
    }

    @ExceptionHandler(CustomerNotFoundByEmail.class)
    public ResponseEntity<ErrorResponse> handleNotFoundByEmail(CustomerNotFoundByEmail ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, Map.of("email", ex.getMessage()), request);
    }

    @ExceptionHandler(CustomerNotFoundByDocumentNumberException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundByDocumentNumber(CustomerNotFoundByDocumentNumberException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, Map.of("documentNumber", ex.getMessage()), request);
    }

    @ExceptionHandler(EmailDuplicatedException.class)
    public ResponseEntity<ErrorResponse> handleEmailDuplicated(EmailDuplicatedException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.CONFLICT, Map.of("email", ex.getMessage()), request);
    }

    @ExceptionHandler(PhoneNumberDuplicatedException.class)
    public ResponseEntity<ErrorResponse> handlePhoneNumberDuplicated(PhoneNumberDuplicatedException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.CONFLICT, Map.of("phoneNumber", ex.getMessage()), request);
    }

    @ExceptionHandler(DocumentNumberDuplicatedException.class)
    public ResponseEntity<ErrorResponse> handleDocumentNumberDuplicated(DocumentNumberDuplicatedException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.CONFLICT, Map.of("documentNumber", ex.getMessage()), request);
    }

    @ExceptionHandler(InvalidEmailFormatException.class)
    public ResponseEntity<ErrorResponse> handleInvalidEmail(InvalidEmailFormatException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("email", ex.getMessage()), request);
    }

    @ExceptionHandler(InvalidPhoneNumberFormatException.class)
    public ResponseEntity<ErrorResponse> handleInvalidPhoneNumber(InvalidPhoneNumberFormatException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("phoneNumber", ex.getMessage()), request);
    }

    @ExceptionHandler(InvalidDocumentNumberFormatException.class)
    public ResponseEntity<ErrorResponse> handleInvalidDocumentNumber(InvalidDocumentNumberFormatException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, Map.of("documentNumber", ex.getMessage()), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        fieldError -> fieldError.getDefaultMessage() == null ? "Invalid value" : fieldError.getDefaultMessage(),
                        (existingMessage, newMessage) -> existingMessage
                ));
        return buildResponse(HttpStatus.BAD_REQUEST, errors, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception on {}", request.getRequestURI(), ex);
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, Map.of("error", "Unexpected error"), request);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, Map<String, String> errors, HttpServletRequest request) {
        ErrorResponse body = new ErrorResponse(
                status.value(),
                errors,
                request.getRequestURI(),
                Instant.now()
        );
        return ResponseEntity.status(status).body(body);
    }
}
