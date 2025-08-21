package com.lastpay.controller;

import com.lastpay.dtos.request.CustomerRequestDto;
import com.lastpay.repository.CustomerRepository;
import com.lastpay.services.BankService;
import com.lastpay.services.CustomerRequestService;
import com.lastpay.services.InsuranceService;
import com.lastpay.utils.ServiceResponse;
import com.lastpay.utils.Utils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
@RequestMapping("/api/v1/customer")
public class CustomerRequestController {

    private final CustomerRequestService requestService;

    public CustomerRequestController(CustomerRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping("/request")
    public ResponseEntity<ServiceResponse<?>> submitRequest(@Valid @RequestBody CustomerRequestDto dto) {
        ServiceResponse<?> response = requestService.processRequest(dto);
     return ResponseEntity
                .status(Utils.resolveOrFallback(response.getStatusCode()))
                .body(response);
    }
}
