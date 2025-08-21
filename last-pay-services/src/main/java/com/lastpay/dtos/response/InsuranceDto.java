package com.lastpay.dtos.response;


public class InsuranceDto {
    private double premium;

    public InsuranceDto(double premium) {
        this.premium = premium;
    }

    public double getPremium() { return premium; }
    public void setPremium(double premium) { this.premium = premium; }
}
