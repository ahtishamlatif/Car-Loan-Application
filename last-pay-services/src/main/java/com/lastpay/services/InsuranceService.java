package com.lastpay.services;

import com.lastpay.dtos.response.InsuranceDto;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class InsuranceService {
    public InsuranceDto getInsurancePremium(String model) {
        // Mocked premium
        double premium = 2000 + Math.random() * 1500;
        return new InsuranceDto(premium);
    }
}
