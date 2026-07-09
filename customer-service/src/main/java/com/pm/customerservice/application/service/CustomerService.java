package com.pm.customerservice.application.service;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.model.exception.*;
import com.pm.customerservice.domain.port.in.CustomerUseCase;
import com.pm.customerservice.domain.port.in.command.CustomerPatchCommand;
import com.pm.customerservice.domain.port.out.CustomerRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CustomerService implements CustomerUseCase {

    private final CustomerRepositoryPort customerRepositoryPort;

    @Override
    public Customer save(Customer customer) {

        validateCustomerDuplicatedFieldsToCreate(customer);

        return customerRepositoryPort.save(customer);
    }

    @Override
    public Customer findById(UUID id) {
        return customerRepositoryPort.findById(id)
                .orElseThrow(() -> new CustomerNotFoundByUUIDException(id));
    }

    @Override
    public Customer findByDocumentNumber(String documentNumber) {
        return customerRepositoryPort.findByDocumentNumber(documentNumber)
                .orElseThrow(() -> new CustomerNotFoundByDocumentNumberException(documentNumber));
    }

    @Override
    public Customer findByEmail(String email) {
        return customerRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new CustomerNotFoundByEmail(email));
    }

    @Override
    public void deleteById(UUID id) {
        customerRepositoryPort.deleteById(id);
    }

    @Override
    public List<Customer> findAll() {
        return customerRepositoryPort.findAll();
    }

    @Override
    public Customer update(Customer customer) {

        UUID id = customer.id();

        if(!customerRepositoryPort.existsById(id))
            throw new CustomerNotFoundByUUIDException(id);

        String documentNumber = customer.documentNumber();
        if(customerRepositoryPort.existsByDocumentNumberAndIdNot( documentNumber, id )) throw new DocumentNumberDuplicatedException(documentNumber);

        String email = customer.email();
        if(customerRepositoryPort.existsByEmailAndIdNot(email, id)) throw new EmailDuplicatedException(email);

        String phoneNumber = customer.phoneNumber();
        if(customerRepositoryPort.existsByPhoneNumberAndIdNot(phoneNumber, id)) throw new PhoneNumberDuplicatedException(phoneNumber);

        return customerRepositoryPort.save(
                Customer.update(
                        id,
                        customer.firstName(),
                        customer.lastName(),
                        customer.email(),
                        customer.phoneNumber(),
                        customer.address(),
                        customer.dateOfBirth(),
                        customer.documentNumber())
        );
    }

    @Override
    public Customer patch(UUID id,CustomerPatchCommand patchCommand) {

        Customer foundCustomer = customerRepositoryPort.findById(id)
                .orElseThrow(() -> new CustomerNotFoundByUUIDException(id));

        Customer toUpdate = Customer.update(
                foundCustomer.id(),
                patchCommand.firstName() == null ? foundCustomer.firstName() : patchCommand.firstName(),
                patchCommand.lastName()  == null ? foundCustomer.lastName() : patchCommand.lastName(),
                patchCommand.email() == null ? foundCustomer.email() : patchCommand.email(),
                patchCommand.phoneNumber() == null ? foundCustomer.phoneNumber() : patchCommand.phoneNumber(),
                patchCommand.address() == null ? foundCustomer.address(): patchCommand.address(),
                patchCommand.dateOfBirth() == null ? foundCustomer.dateOfBirth() : patchCommand.dateOfBirth(),
                patchCommand.documentNumber() ==  null ? foundCustomer.documentNumber() : patchCommand.documentNumber()
        );

        if (customerRepositoryPort.existsByDocumentNumberAndIdNot(toUpdate.documentNumber(), toUpdate.id() ))
            throw new DocumentNumberDuplicatedException(toUpdate.documentNumber());

        if (customerRepositoryPort.existsByEmailAndIdNot(toUpdate.email(), toUpdate.id()))
            throw new EmailDuplicatedException(toUpdate.email());

        if (customerRepositoryPort.existsByPhoneNumberAndIdNot(toUpdate.phoneNumber(), toUpdate.id()))
            throw new PhoneNumberDuplicatedException(toUpdate.phoneNumber());

        return customerRepositoryPort.save(toUpdate);
    }

    @Override
    public boolean existsByCustomerId(UUID customerId) {
        boolean exists = customerRepositoryPort.existsById(customerId);
        if (!exists) throw new CustomerNotFoundByUUIDException(customerId);
        return true;
    }

    private void validateCustomerDuplicatedFieldsToCreate(Customer newCustomer) {
        String documentNumber = newCustomer.documentNumber();
        if(customerRepositoryPort.existsByDocumentNumber( documentNumber )) throw new DocumentNumberDuplicatedException(documentNumber);

        String email = newCustomer.email();
        if(customerRepositoryPort.existsByEmail(email)) throw new EmailDuplicatedException(email);

        String phoneNumber = newCustomer.phoneNumber();
        if(customerRepositoryPort.existsByPhoneNumber(phoneNumber)) throw new PhoneNumberDuplicatedException(phoneNumber);
    }
}
