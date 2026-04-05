package com.electricity.electricity_bill_system.controller;

import com.electricity.electricity_bill_system.entity.Payment;
import com.electricity.electricity_bill_system.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // POST /api/payments/pay?billId=1&amount=1000
    @PostMapping("/pay")
    public ResponseEntity<Payment> payBill(
            @RequestParam Long billId,
            @RequestParam Double amount) {

        Payment payment = paymentService.payBill(billId, amount);
        return new ResponseEntity<>(payment, HttpStatus.CREATED);
    }

    // GET /api/payments/bill/1
    @GetMapping("/bill/{billId}")
    public ResponseEntity<List<Payment>> getPaymentsByBill(
            @PathVariable Long billId) {

        List<Payment> payments = paymentService.getPaymentsByBill(billId);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    // GET /api/payments/1
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(
            @PathVariable Long id) {

        Payment payment = paymentService.getPaymentById(id);
        return new ResponseEntity<>(payment, HttpStatus.OK);
    }
}
