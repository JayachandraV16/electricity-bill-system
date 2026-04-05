package com.electricity.electricity_bill_system.repository;

import com.electricity.electricity_bill_system.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {

    // Get all bills for a specific customer
    List<Bill> findByCustomerId(Long customerId);

    // Get all unpaid bills for a customer
    List<Bill> findByCustomerIdAndStatus(Long customerId, String status);

}
