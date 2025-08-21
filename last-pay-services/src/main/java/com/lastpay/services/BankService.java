package com.lastpay.services;


import com.lastpay.dtos.response.BankDto;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BankService {
    public BankDto getLoanApproval(double carPrice) {
        boolean approved = carPrice <= 50000; // Simple logic
        double loanAmount = approved ? carPrice * 0.8 : 0;

        return new BankDto(approved, loanAmount);
    }
}
