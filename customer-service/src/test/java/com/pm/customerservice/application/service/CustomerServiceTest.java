package com.pm.customerservice.application.service;


import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.model.exception.CustomerNotFoundByUUIDException;
import com.pm.customerservice.domain.model.exception.DocumentNumberDuplicatedException;
import com.pm.customerservice.domain.model.exception.EmailDuplicatedException;
import com.pm.customerservice.domain.model.exception.PhoneNumberDuplicatedException;
import com.pm.customerservice.domain.port.out.CustomerRepositoryPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldCreateANewCustomer() {
        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.save(customer)).thenReturn(customer);

        Customer result = customerService.save(customer);

        Assertions.assertEquals(customer, result);
    }

    @Test
    void shouldThrowDocumentNumberDuplicatedExceptionWhenDocumentAlreadyExists(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.existsByDocumentNumber(customer.documentNumber())).thenReturn(true);

        Assertions.assertThrows(DocumentNumberDuplicatedException.class, ()  -> customerService.save(customer));
    }

    @Test
    void shouldThrowEmailDuplicatedExceptionWhenEmailAlreadyExists(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.existsByEmail(customer.email())).thenReturn(true);

        Assertions.assertThrows(EmailDuplicatedException.class, ()  -> customerService.save(customer));
    }

    @Test
    void shouldThrowPhoneNumberDuplicatedExceptionWhenPhoneNumberAlreadyExists(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.existsByPhoneNumber(customer.phoneNumber())).thenReturn(true);

        Assertions.assertThrows(PhoneNumberDuplicatedException.class, ()  -> customerService.save(customer));
    }

    @Test
    void shouldFindACustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.findById(customer.id())).thenReturn(Optional.of(customer));

        Customer result = customerService.findById(customer.id());

        Assertions.assertEquals(customer, result);
    }

    @Test
    void shouldNotFindACustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.findById(customer.id())).thenReturn(Optional.empty());

        Assertions.assertThrows(CustomerNotFoundByUUIDException.class, ()  -> customerService.findById(customer.id()));
    }

    @Test
    void shouldThrowCustomerNotFoundExceptionWhenUpdatingCustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        Mockito.when(customerRepositoryPort.existsById(customer.id())).thenReturn(false);

        Assertions.assertThrows(CustomerNotFoundByUUIDException.class, ()  -> customerService.update(customer));
    }

    @Test
    void shouldThrowDocumentNumberDuplicatedExceptionWhenUpdatingCustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        UUID id = customer.id();

        Mockito.when(customerRepositoryPort.existsById(id)).thenReturn(true);
        Mockito.when(customerRepositoryPort.existsByDocumentNumberAndIdNot(customer.documentNumber(),id)).thenReturn(true);

        Assertions.assertThrows(DocumentNumberDuplicatedException.class, ()  -> customerService.update(customer));
    }

    @Test
    void shouldThrowEmailDuplicatedExceptionWhenUpdatingCustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        UUID id = customer.id();

        Mockito.when(customerRepositoryPort.existsById(id)).thenReturn(true);
        Mockito.when(customerRepositoryPort.existsByEmailAndIdNot(customer.email(),id)).thenReturn(true);

        Assertions.assertThrows(EmailDuplicatedException.class, ()  -> customerService.update(customer));
    }

    @Test
    void shouldThrowPhoneDuplicatedExceptionWhenUpdatingCustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        UUID id = customer.id();

        Mockito.when(customerRepositoryPort.existsById(id)).thenReturn(true);
        Mockito.when(customerRepositoryPort.existsByPhoneNumberAndIdNot(customer.phoneNumber(),id)).thenReturn(true);


        Assertions.assertThrows(PhoneNumberDuplicatedException.class, ()  -> customerService.update(customer));
    }

    @Test
    void shouldUpdateCustomer(){

        Customer customer = Customer.create(
                "Juan",
                "Perez",
                "juan@mail.com",
                "983596387",
                "Av. Siempre Viva",
                LocalDate.of(2020,1,1),
                "70383817");

        UUID id = customer.id();
        Mockito.when(customerRepositoryPort.existsById(id)).thenReturn(true);
        Mockito.when(customerRepositoryPort.save(customer)).thenReturn(customer);

        Customer result = customerService.update(customer);
        Assertions.assertEquals(result, customer);
    }

}
