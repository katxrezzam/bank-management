package com.pm.customerservice.infraestructure.port.in.web.controller;

import com.pm.customerservice.domain.port.in.CustomerUseCase;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerPatchRequest;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerRequest;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerResponse;
import com.pm.customerservice.infraestructure.port.in.web.mapper.CustomerWebMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("customers")
@AllArgsConstructor
public class CustomerController {

    private final CustomerUseCase useCase;


    @GetMapping
    public ResponseEntity<List<CustomerResponse>> findAll() {
        return ResponseEntity.ok(
                useCase.findAll().stream().map(CustomerWebMapper::toCustomerResponse).toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(
                CustomerWebMapper.toCustomerResponse(useCase.findById(id))
        );
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Void> existsById(@PathVariable UUID id) {
        useCase.existsByCustomerId(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> save(@Valid @RequestBody CustomerRequest customerRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CustomerWebMapper.toCustomerResponse(
                        useCase.save(
                                CustomerWebMapper.toCustomerForCreate(customerRequest)
                        )
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable UUID id, @Valid @RequestBody CustomerRequest customerRequest) {
        return ResponseEntity.ok(
                CustomerWebMapper.toCustomerResponse(
                        useCase.update(
                                CustomerWebMapper.toCustomerForUpdate(id, customerRequest)
                        )
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CustomerResponse> patch(@PathVariable UUID id, @RequestBody CustomerPatchRequest customerPatchRequest) {
        return ResponseEntity.ok(
                CustomerWebMapper.toCustomerResponse(
                        useCase.patch(
                                id,
                                CustomerWebMapper.customerPatchCommand(customerPatchRequest)
                        )
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        useCase.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
