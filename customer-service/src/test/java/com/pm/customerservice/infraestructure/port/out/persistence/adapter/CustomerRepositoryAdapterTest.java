package com.pm.customerservice.infraestructure.port.out.persistence.adapter;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.infraestructure.port.out.persistence.repository.JpaCustomerRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;
import java.util.Optional;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CustomerRepositoryAdapterTest {

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");

    @DynamicPropertySource
    static void overrideProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private JpaCustomerRepository jpaCustomerRepository;

    private CustomerRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new CustomerRepositoryAdapter(jpaCustomerRepository);
    }

    @Test
    void shouldSaveAndFindCustomerById() {
        Customer customer = Customer.create("Juan", "Perez", "juan@mail.com", "983596387", "Av. Siempre Viva", LocalDate.of(2020,1,1), "70383817");

        Customer saved = adapter.save(customer);

        Optional<Customer> found = adapter.findById(saved.id());

        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals(customer, found.get());
    }
}
