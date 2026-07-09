package com.pm.customerservice.infraestructure.port.out.persistence.repository;

import com.pm.customerservice.infraestructure.port.out.persistence.entity.CustomerEntity;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaCustomerRepository extends JpaRepository<CustomerEntity, UUID> {
    Optional<CustomerEntity> findByDocumentNumber(String documentNumber);
    Optional<CustomerEntity> findByEmail(String email);
    boolean existsById(@NonNull UUID id);
    boolean  existsByDocumentNumber(String documentNumber);
    boolean  existsByEmail(String email);
    boolean  existsByPhoneNumber(String phoneNumber);
    boolean existsByEmailAndIdNot(String email, UUID id);
    boolean existsByPhoneNumberAndIdNot(String phoneNumber, UUID id);
    boolean existsByDocumentNumberAndIdNot(String documentNumber, UUID id);
}
