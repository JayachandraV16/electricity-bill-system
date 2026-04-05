package com.electricity.electricity_bill_system.service;

import com.electricity.electricity_bill_system.entity.Bill;
import com.electricity.electricity_bill_system.entity.Customer;
import com.electricity.electricity_bill_system.repository.BillRepository;
import com.electricity.electricity_bill_system.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.electricity.electricity_bill_system.exception.ResourceNotFoundException;
import java.time.LocalDate;
import java.util.List;

@Service
public class BillService {

    // Fixed rate per unit in rupees
    private static final double RATE_PER_UNIT = 5.0;

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private CustomerRepository customerRepository;

    // Generate a new bill for a customer
    public Bill generateBill(Long customerId, Double unitsConsumed) {

        // Step 1 - Find the customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + customerId));

        // Step 2 - Calculate bill amount
        Double billAmount = unitsConsumed * RATE_PER_UNIT;

        // Step 3 - Create new bill object
        Bill bill = new Bill();
        bill.setCustomer(customer);
        bill.setUnitsConsumed(unitsConsumed);
        bill.setBillAmount(billAmount);
        bill.setDueAmount(billAmount); // full amount is due initially
        bill.setStatus("UNPAID");
        bill.setBillDate(LocalDate.now());

        // Step 4 - Save and return
        return billRepository.save(bill);
    }

    // Get all bills
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    // Get bill by ID
    public Bill getBillById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Bill not found with id: " + id));
    }

    // Get all bills for a customer
    public List<Bill> getBillsByCustomer(Long customerId) {
        return billRepository.findByCustomerId(customerId);
    }

    // Get outstanding (unpaid) bills for a customer
    public List<Bill> getOutstandingBills(Long customerId) {
        return billRepository.findByCustomerIdAndStatus(customerId, "UNPAID");
    }
}
