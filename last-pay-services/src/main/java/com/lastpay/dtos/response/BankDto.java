package com.lastpay.dtos.response;

public class BankDto {
    private boolean approved;
    private double loanAmount;

    public BankDto(boolean approved, double loanAmount) {
        this.approved = approved;
        this.loanAmount = loanAmount;
    }

    // Getters & Setters
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }
}