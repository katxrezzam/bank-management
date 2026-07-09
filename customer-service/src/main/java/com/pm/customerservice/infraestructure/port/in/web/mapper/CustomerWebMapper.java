package com.pm.customerservice.infraestructure.port.in.web.mapper;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.port.in.command.CustomerPatchCommand;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerPatchRequest;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerRequest;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerResponse;

import java.util.UUID;

public class CustomerWebMapper {
    public static CustomerResponse toCustomerResponse(Customer customer){
        return CustomerResponse.builder()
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

    public static Customer toCustomerForCreate(CustomerRequest customerRequest){
        return Customer.create(
                customerRequest.firstName(),
                customerRequest.lastName(),
                customerRequest.email(),
                customerRequest.phoneNumber(),
                customerRequest.address(),
                customerRequest.dateOfBirth(),
                customerRequest.documentNumber()
        );
    }

    public static Customer toCustomerForUpdate(UUID id, CustomerRequest customerRequest){
        return Customer.update(
                id,
                customerRequest.firstName(),
                customerRequest.lastName(),
                customerRequest.email(),
                customerRequest.phoneNumber(),
                customerRequest.address(),
                customerRequest.dateOfBirth(),
                customerRequest.documentNumber()
        );
    }

    public static CustomerPatchCommand customerPatchCommand(CustomerPatchRequest customerPatchRequest){
        return new CustomerPatchCommand(
                customerPatchRequest.firstName(),
                customerPatchRequest.lastName(),
                customerPatchRequest.email(),
                customerPatchRequest.phoneNumber(),
                customerPatchRequest.address(),
                customerPatchRequest.dateOfBirth(),
                customerPatchRequest.documentNumber()
        );
    }
}
