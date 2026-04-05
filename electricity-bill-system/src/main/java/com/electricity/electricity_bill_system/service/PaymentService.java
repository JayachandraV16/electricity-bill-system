package com.electricity.electricity_bill_system.service;

import com.electricity.electricity_bill_system.entity.Bill;
import com.electricity.electricity_bill_system.entity.Payment;
import com.electricity.electricity_bill_system.repository.BillRepository;
import com.electricity.electricity_bill_system.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.electricity.electricity_bill_system.exception.ResourceNotFoundException;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BillRepository billRepository;

    // Pay a bill
    public Payment payBill(Long billId, Double amountPaid) {

        // Step 1 - Find the bill
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Bill not found with id: " + billId));

        // Step 2 - Check if bill is already paid
        if (bill.getStatus().equals("PAID")) {
            throw new RuntimeException(
                    "Bill is already fully paid!");
        }

        // Step 3 - Check if amount is valid
        if (amountPaid <= 0) {
            throw new RuntimeException(
                    "Payment amount must be greater than 0!");
        }

        // Step 4 - Check if amount is more than due
        if (amountPaid > bill.getDueAmount()) {
            throw new ResourceNotFoundException(
                    "Payment amount cannot exceed due amount of: "
                            + bill.getDueAmount());
        }

        // Step 5 - Update due amount
        Double newDueAmount = bill.getDueAmount() - amountPaid;
        bill.setDueAmount(newDueAmount);

        // Step 6 - If due amount is 0, mark bill as PAID
        if (newDueAmount == 0) {
            bill.setStatus("PAID");
        }

        // Step 7 - Save updated bill
        billRepository.save(bill);

        // Step 8 - Create and save payment record
        Payment payment = new Payment();
        payment.setBill(bill);
        payment.setAmountPaid(amountPaid);
        payment.setPaymentDate(LocalDate.now());

        return paymentRepository.save(payment);
    }

    // Get all payments for a bill
    public List<Payment> getPaymentsByBill(Long billId) {
        return paymentRepository.findByBillId(billId);
    }

    // Get payment by ID
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Payment not found with id: " + id));
    }
}
