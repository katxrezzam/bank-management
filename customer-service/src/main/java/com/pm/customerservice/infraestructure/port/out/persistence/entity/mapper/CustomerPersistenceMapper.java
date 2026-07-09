package com.pm.customerservice.infraestructure.port.out.persistence.entity.mapper;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.infraestructure.port.out.persistence.entity.CustomerEntity;

public class CustomerPersistenceMapper {

    public static Customer toDomain(CustomerEntity customerEntity) {
        return new Customer(
                customerEntity.getId(),
                customerEntity.getFirstName(),
                customerEntity.getLastName(),
                customerEntity.getEmail(),
                customerEntity.getPhoneNumber(),
                customerEntity.getAddress(),
                customerEntity.getDateOfBirth(),
                customerEntity.getDocumentNumber()
        );
    }

    public static CustomerEntity toEntity(Customer customer) {
        return CustomerEntity.builder()
                .id(customer.id())
                .firstName(customer.firstName())
                .lastName(customer.lastName())
                .email(customer.email())
                .phoneNumber(customer.phoneNumber())
                .address(customer.address())
                .dateOfBirth(customer.dateOfBirth())
                .documentNumber(customer.documentNumber())
                .build();
    }
}
