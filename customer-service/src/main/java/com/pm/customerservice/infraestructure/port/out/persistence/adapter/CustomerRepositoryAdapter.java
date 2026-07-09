package com.pm.customerservice.infraestructure.port.out.persistence.adapter;

import com.pm.customerservice.domain.model.Customer;
import com.pm.customerservice.domain.port.out.CustomerRepositoryPort;
import com.pm.customerservice.infraestructure.port.out.persistence.entity.mapper.CustomerPersistenceMapper;
import com.pm.customerservice.infraestructure.port.out.persistence.repository.JpaCustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class CustomerRepositoryAdapter  implements CustomerRepositoryPort {

    private final JpaCustomerRepository jpaCustomerRepository;

    @Override
    public Customer save(Customer customer) {
        return CustomerPersistenceMapper.toDomain(
                jpaCustomerRepository.save(
                        CustomerPersistenceMapper.toEntity(customer)
                )
        );
    }

    @Override
    public Optional<Customer> findById(UUID id) {
        return jpaCustomerRepository.findById(id)
                .map(CustomerPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Customer> findByDocumentNumber(String documentNumber) {
        return jpaCustomerRepository.findByDocumentNumber(documentNumber)
                .map(CustomerPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return jpaCustomerRepository.findByEmail(email)
                .map(CustomerPersistenceMapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        jpaCustomerRepository.deleteById(id);
    }

    @Override
    public List<Customer> findAll() {
        return jpaCustomerRepository.findAll().stream().map(CustomerPersistenceMapper::toDomain).toList();
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaCustomerRepository.existsById(id);
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return jpaCustomerRepository.existsByDocumentNumber(documentNumber);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaCustomerRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByPhoneNumber(String phoneNumber) {
        return jpaCustomerRepository.existsByPhoneNumber(phoneNumber);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, UUID id) {
        return jpaCustomerRepository.existsByEmailAndIdNot(email, id);
    }

    @Override
    public boolean existsByPhoneNumberAndIdNot(String phoneNumber, UUID id) {
        return jpaCustomerRepository.existsByPhoneNumberAndIdNot(phoneNumber, id);
    }

    @Override
    public boolean existsByDocumentNumberAndIdNot(String documentNumber, UUID id) {
        return jpaCustomerRepository.existsByDocumentNumberAndIdNot(documentNumber, id);
    }
}
