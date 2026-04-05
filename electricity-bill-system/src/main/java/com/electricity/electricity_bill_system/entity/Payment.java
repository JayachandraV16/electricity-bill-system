package com.electricity.electricity_bill_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // How much was paid
    private Double amountPaid;

    // Date of payment
    private LocalDate paymentDate;

    // Many payments can be made for one bill
    @ManyToOne
    @JoinColumn(name = "bill_id", nullable = false)
    private Bill bill;

    // =====================
    // Constructors
    // =====================

    public Payment() {
    }

    public Payment(Long id, Double amountPaid,
                   LocalDate paymentDate, Bill bill) {
        this.id = id;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.bill = bill;
    }

    // =====================
    // Getters
    // =====================

    public Long getId() { return id; }
    public Double getAmountPaid() { return amountPaid; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public Bill getBill() { return bill; }

    // =====================
    // Setters
    // =====================

    public void setId(Long id) { this.id = id; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public void setBill(Bill bill) { this.bill = bill; }
}
