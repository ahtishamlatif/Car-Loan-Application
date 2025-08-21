package com.lastpay.dtos.response;

public class CarDto {
    private String model;
    private double price;
    private String specs;

    public CarDto(String model, double price, String specs) {
        this.model = model;
        this.price = price;
        this.specs = specs;
    }

    // Getters and Setters
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSpecs() { return specs; }
    public void setSpecs(String specs) { this.specs = specs; }
}