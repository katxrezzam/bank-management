package com.pm.customerservice.domain.port.in;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.port.in.command.CustomerPatchCommand;

import java.util.List;
import java.util.UUID;

public interface CustomerUseCase {
    Customer save(Customer customer);
    Customer findById(UUID id);
    Customer findByDocumentNumber(String documentNumber);
    Customer findByEmail(String email);
    void deleteById(UUID id);
    List<Customer> findAll();
    Customer update(Customer customer);
    Customer patch(UUID id, CustomerPatchCommand patchCommand);
    boolean existsByCustomerId(UUID customerId);
}
