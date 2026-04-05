package com.electricity.electricity_bill_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // How many units the customer consumed
    private Double unitsConsumed;

    // Bill amount = unitsConsumed x ratePerUnit
    private Double billAmount;

    // Due amount remaining to pay
    private Double dueAmount;

    // UNPAID or PAID
    private String status;

    // Date when bill was generated
    private LocalDate billDate;

    // Many bills can belong to one customer
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Constructors

    public Bill() {
    }

    public Bill(Long id, Double unitsConsumed, Double billAmount,
                Double dueAmount, String status,
                LocalDate billDate, Customer customer) {
        this.id = id;
        this.unitsConsumed = unitsConsumed;
        this.billAmount = billAmount;
        this.dueAmount = dueAmount;
        this.status = status;
        this.billDate = billDate;
        this.customer = customer;
    }

    // Getters

    public Long getId() { return id; }
    public Double getUnitsConsumed() { return unitsConsumed; }
    public Double getBillAmount() { return billAmount; }
    public Double getDueAmount() { return dueAmount; }
    public String getStatus() { return status; }
    public LocalDate getBillDate() { return billDate; }
    public Customer getCustomer() { return customer; }

    // Setters

    public void setId(Long id) { this.id = id; }
    public void setUnitsConsumed(Double unitsConsumed) { this.unitsConsumed = unitsConsumed; }
    public void setBillAmount(Double billAmount) { this.billAmount = billAmount; }
    public void setDueAmount(Double dueAmount) { this.dueAmount = dueAmount; }
    public void setStatus(String status) { this.status = status; }
    public void setBillDate(LocalDate billDate) { this.billDate = billDate; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}