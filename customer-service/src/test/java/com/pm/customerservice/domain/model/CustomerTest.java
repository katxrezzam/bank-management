package com.pm.customerservice.domain.model;

import com.pm.customerservice.domain.model.exception.InvalidEmailFormatException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class CustomerTest {


    @Test
    void shouldThrowException(){

        Assertions.assertThrows(InvalidEmailFormatException.class, () -> Customer.create("hola"
                , "lastName"
                , "email"
                , "983596387"
                , "addres"
                , LocalDate.parse("2020-01-01")
                , "70383817"));
    }

    @Test
    void shouldCreateACustomerId(){
        Customer customer = Customer.create("hola"
                , "lastName"
                , "email@hotmail.com"
                , "983596387"
                , "addres"
                , LocalDate.parse("2020-01-01")
                , "70383817");

        Assertions.assertNotNull(customer.id());
    }

    @Test
    void shouldCreateACustomer(){
        Customer customer = Customer.create("hola"
                , "lastName"
                , "email@hotmail.com"
                , "983596387"
                , "addres"
                , LocalDate.parse("2020-01-01")
                , "70383817");

        Assertions.assertEquals("hola",customer.firstName());
        Assertions.assertEquals("lastName",customer.lastName());
        Assertions.assertEquals("email@hotmail.com",customer.email());
        Assertions.assertEquals("983596387",customer.phoneNumber());
        Assertions.assertEquals("addres",customer.address());
        Assertions.assertEquals(LocalDate.of(2020,1,1),customer.dateOfBirth());
        Assertions.assertEquals("70383817",customer.documentNumber());
    }

}

