package com.lastpay.dtos.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CustomerRequestDto {
    @NotBlank(message = "Please Provide User Name")
    private String name;
    @NotBlank(message = "Please Provide User Email")
    @Email(message = "Please provide a valid email address")
    private String email;
    @NotBlank(message = "Please Provide User Phone Number")
    private String phone;
    @NotBlank(message = "Please Provide Car Model")
    private String carModel;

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

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }
}
