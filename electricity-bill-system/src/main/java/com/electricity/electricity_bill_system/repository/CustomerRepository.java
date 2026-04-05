package com.electricity.electricity_bill_system.repository;

import com.electricity.electricity_bill_system.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Custom query — find customer by email
    Optional<Customer> findByEmail(String email);

    // Custom query — check if email already exists
    boolean existsByEmail(String email);

}
