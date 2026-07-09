package com.pm.customerservice.infraestructure.port.in.web.controller;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.port.in.CustomerUseCase;
import com.pm.customerservice.domain.port.in.command.CustomerPatchCommand;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerPatchRequest;
import com.pm.customerservice.infraestructure.port.in.web.dto.CustomerRequest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@WebMvcTest(CustomerController.class)
@AutoConfigureMockMvc(addFilters = false)
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CustomerUseCase useCase;

    @Test
    void shouldReturnCustomerById() throws Exception {
        Customer customer = Customer.create(
                "Juan"
                , "Perez"
                , "juan@mail.com"
                , "983596387"
                , "Av. Siempre Viva"
                , LocalDate.of(2020,1,1)
                , "70383817");

        Mockito.when(useCase.findById(customer.id())).thenReturn(customer);

        mockMvc.perform(MockMvcRequestBuilders.get("/customers/{id}", customer.id()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(customer.id().toString()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("juan@mail.com"));
    }

    @Test
    void shouldReturnCustomerWhenSaving() throws Exception {

        Customer savedCustomer = Customer.create(
                "Juan"
                , "Perez"
                , "juan@mail.com"
                , "983596387"
                , "Av. Siempre Viva"
                , LocalDate.of(2020,1,1)
                , "70383817");

        CustomerRequest request = CustomerRequest.builder()
                .firstName("Juan")
                .lastName("Perez")
                .email("juan@mail.com")
                .phoneNumber("983596387")
                .address("Av. Siempre Viva")
                .dateOfBirth(LocalDate.of(2020,1,1))
                .documentNumber("70383817")
                .build();

        String json = objectMapper.writeValueAsString(request);

        Mockito.when(useCase.save(Mockito.any(Customer.class))).thenReturn(savedCustomer);

        mockMvc.perform(MockMvcRequestBuilders.post("/customers").contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(MockMvcResultMatchers.status().isCreated());
    }

    @Test
    void shouldReturnCustomerWhenUpdating() throws Exception {

        Customer savedCustomer = Customer.create(
                "Juan"
                , "Perez"
                , "juan@mail.com"
                , "983596387"
                , "Av. Siempre Viva"
                , LocalDate.of(2020,1,1)
                , "70383817");

        UUID id = savedCustomer.id();

        CustomerRequest request = CustomerRequest.builder()
                .firstName("Juan")
                .lastName("Perez")
                .email("juan@mail.com")
                .phoneNumber("983596387")
                .address("Av. Siempre Viva")
                .dateOfBirth(LocalDate.of(2020,1,1))
                .documentNumber("70383817")
                .build();

        String json = objectMapper.writeValueAsString(request);
        Mockito.when(useCase.update(savedCustomer)).thenReturn(savedCustomer);

        mockMvc.perform(MockMvcRequestBuilders.put("/customers/{id}", id).contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(savedCustomer.id().toString()));
    }

    @Test
    void shouldReturnCustomerWhenPatching() throws Exception {

        Customer savedCustomer = Customer.create(
                "Juan"
                , "Perez"
                , "juan@mail.com"
                , "983596387"
                , "Av. Siempre Viva"
                , LocalDate.of(2020,1,1)
                , "70383817");

        UUID id = savedCustomer.id();

        CustomerPatchCommand patchCommand = new CustomerPatchCommand(savedCustomer.firstName(),
                savedCustomer.lastName(),
                savedCustomer.email(),
                savedCustomer.phoneNumber(),
                savedCustomer.address(),
                savedCustomer.dateOfBirth(),
                savedCustomer.documentNumber());

        CustomerPatchRequest request = CustomerPatchRequest.builder()
                .firstName("Juan")
                .lastName("Perez")
                .email("juan@mail.com")
                .phoneNumber("983596387")
                .address("Av. Siempre Viva")
                .dateOfBirth(LocalDate.of(2020,1,1))
                .documentNumber("70383817")
                .build();

        String json = objectMapper.writeValueAsString(request);
        Mockito.when(useCase.patch(id,patchCommand)).thenReturn(savedCustomer);

        mockMvc.perform(MockMvcRequestBuilders.patch("/customers/{id}", id).contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(savedCustomer.id().toString()));
    }

    @Test
    void shouldReturnNoContentWhenDeleting() throws Exception {

        UUID id = UUID.randomUUID();

        mockMvc.perform(MockMvcRequestBuilders.delete("/customers/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(useCase).deleteById(id);
    }

    @Test
    void shouldReturnListOfCustomerWhenConsulting() throws Exception {

        Customer customer = Customer.create(
                "Juan"
                , "Perez"
                , "juan@mail.com"
                , "983596387"
                , "Av. Siempre Viva"
                , LocalDate.of(2020,1,1)
                , "70383817");

        Mockito.when(useCase.findAll()).thenReturn(List.of(customer));

        mockMvc.perform(MockMvcRequestBuilders.get("/customers"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.[0].firstName").value("Juan"));


    }
}
