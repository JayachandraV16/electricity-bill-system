package com.electricity.electricity_bill_system.controller;

import com.electricity.electricity_bill_system.entity.Bill;
import com.electricity.electricity_bill_system.service.BillService;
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
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService billService;

    // POST /api/bills/generate?customerId=1&units=200
    @PostMapping("/generate")
    public ResponseEntity<Bill> generateBill(
            @RequestParam Long customerId,
            @RequestParam Double units) {

        Bill bill = billService.generateBill(customerId, units);
        return new ResponseEntity<>(bill, HttpStatus.CREATED);
    }

    // GET /api/bills
    @GetMapping
    public ResponseEntity<List<Bill>> getAllBills() {
        List<Bill> bills = billService.getAllBills();
        return new ResponseEntity<>(bills, HttpStatus.OK);
    }

    // GET /api/bills/1
    @GetMapping("/{id}")
    public ResponseEntity<Bill> getBillById(@PathVariable Long id) {
        Bill bill = billService.getBillById(id);
        return new ResponseEntity<>(bill, HttpStatus.OK);
    }

    // GET /api/bills/customer/1
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Bill>> getBillsByCustomer(
            @PathVariable Long customerId) {
        List<Bill> bills = billService.getBillsByCustomer(customerId);
        return new ResponseEntity<>(bills, HttpStatus.OK);
    }

    // GET /api/bills/outstanding/1
    @GetMapping("/outstanding/{customerId}")
    public ResponseEntity<List<Bill>> getOutstandingBills(
            @PathVariable Long customerId) {
        List<Bill> bills = billService.getOutstandingBills(customerId);
        return new ResponseEntity<>(bills, HttpStatus.OK);
    }
}
