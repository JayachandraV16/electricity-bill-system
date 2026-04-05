package com.electricity.electricity_bill_system.repository;

import com.electricity.electricity_bill_system.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get all payments for a specific bill
    List<Payment> findByBillId(Long billId);

}

