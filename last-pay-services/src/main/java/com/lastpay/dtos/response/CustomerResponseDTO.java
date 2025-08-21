package com.lastpay.dtos.response;

public class CustomerResponseDTO {
    private String name;
    private String email;
    private String phone;
    private CarDto car;
    private InsuranceDto insurance;
    private BankDto bank;

    public CustomerResponseDTO(String name,String email,String phone, CarDto car, InsuranceDto insurance, BankDto bank) {
        this.name=name;
        this.email=email;
        this.phone=phone;
        this.car = car;
        this.insurance = insurance;
        this.bank = bank;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CarDto getCar() {
        return car;
    }

    public void setCar(CarDto car) {
        this.car = car;
    }

    public InsuranceDto getInsurance() {
        return insurance;
    }

    public void setInsurance(InsuranceDto insurance) {
        this.insurance = insurance;
    }

    public BankDto getBank() {
        return bank;
    }

    public void setBank(BankDto bank) {
        this.bank = bank;
    }
}

