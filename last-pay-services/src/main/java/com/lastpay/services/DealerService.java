package com.lastpay.services;

import com.lastpay.dtos.response.CarDto;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DealerService {
    public CarDto getCarDetails(String model) {
        // Mocked data
        double price = 40000 + Math.random() * 10000;
        String specs = "Engine: 1.8L, Transmission: Automatic";

        return new CarDto(model, price, specs);
    }
}
