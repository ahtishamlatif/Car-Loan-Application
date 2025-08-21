package com.lastpay.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "customer_requests")

public class CustomerRequest extends  AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String carModel;
    private double carPrice;
    private String carSpecs;

    private double insurancePremium;
    private boolean loanApproved;
    private double loanAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public double getCarPrice() {
        return carPrice;
    }

    public void setCarPrice(double carPrice) {
        this.carPrice = carPrice;
    }

    public String getCarSpecs() {
        return carSpecs;
    }

    public void setCarSpecs(String carSpecs) {
        this.carSpecs = carSpecs;
    }

    public double getInsurancePremium() {
        return insurancePremium;
    }

    public void setInsurancePremium(double insurancePremium) {
        this.insurancePremium = insurancePremium;
    }

    public boolean isLoanApproved() {
        return loanApproved;
    }

    public void setLoanApproved(boolean loanApproved) {
        this.loanApproved = loanApproved;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
