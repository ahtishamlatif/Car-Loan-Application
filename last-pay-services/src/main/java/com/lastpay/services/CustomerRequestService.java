package com.lastpay.services;

import com.lastpay.dtos.request.CustomerRequestDto;
import com.lastpay.dtos.response.BankDto;
import com.lastpay.dtos.response.CarDto;
import com.lastpay.dtos.response.CustomerResponseDTO;
import com.lastpay.dtos.response.InsuranceDto;
import com.lastpay.entity.Customer;
import com.lastpay.entity.CustomerRequest;
import com.lastpay.repository.CustomerRepository;
import com.lastpay.repository.CustomerRequestRepository;
import com.lastpay.utils.ServiceResponse;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomerRequestService {



    Logger logger= LoggerFactory.getLogger(CustomerRequestService.class);
    private final CustomerRepository customerRepository;
    private final CustomerRequestRepository requestRepository;
    private final DealerService dealerService;
    private final InsuranceService insuranceService;
    private final BankService bankService;

    public CustomerRequestService(CustomerRepository customerRepository,
                                  CustomerRequestRepository requestRepository,
                                  DealerService dealerService,
                                  InsuranceService insuranceService,
                                  BankService bankService) {
        this.customerRepository = customerRepository;
        this.requestRepository = requestRepository;
        this.dealerService = dealerService;
        this.insuranceService = insuranceService;
        this.bankService = bankService;
    }

    @Transactional
    public ServiceResponse<?> processRequest(CustomerRequestDto dto) {
        logger.info("Processing new customer request | Name: {}, Email: {}, Phone: {}, CarModel: {}",
                dto.getName(), dto.getEmail(), dto.getPhone(), dto.getCarModel());

        try {
            // 1. Customer lookup / create
            Customer customer = customerRepository.findByEmail(dto.getEmail())
                    .orElseGet(() -> {
                        logger.info("No existing customer found for email: {}. Creating new customer record.", dto.getEmail());
                        Customer newCustomer = new Customer();
                        newCustomer.setName(dto.getName());
                        newCustomer.setEmail(dto.getEmail());
                        newCustomer.setPhone(dto.getPhone());
                        return customerRepository.save(newCustomer);
                    });
            logger.info("Customer resolved | ID: {}, Name: {}, Email: {}", customer.getId(), customer.getName(), customer.getEmail());

            // 2. Dealer Service
            CarDto carDetails = dealerService.getCarDetails(dto.getCarModel());
            logger.info("Fetched Car Details | Model: {}, Price: {}, Specs: {}", carDetails.getModel(), carDetails.getPrice(), carDetails.getSpecs());

            // 3. Insurance Service
            InsuranceDto insurance = insuranceService.getInsurancePremium(dto.getCarModel());
            logger.info("Fetched Insurance Premium | CarModel: {}, Premium: {}", dto.getCarModel(), insurance.getPremium());

            // 4. Bank Service
            BankDto bank = bankService.getLoanApproval(carDetails.getPrice());
            logger.info("Bank Loan Evaluation | Approved: {}, LoanAmount: {}", bank.isApproved(), bank.getLoanAmount());

            // 5. Save request
            CustomerRequest request = new CustomerRequest();
            request.setCustomer(customer);
            request.setCarModel(carDetails.getModel());
            request.setCarPrice(carDetails.getPrice());
            request.setCarSpecs(carDetails.getSpecs());
            request.setInsurancePremium(insurance.getPremium());
            request.setLoanApproved(bank.isApproved());
            request.setLoanAmount(bank.getLoanAmount());
            requestRepository.save(request);
            logger.info("Customer request persisted | RequestID: {}, CustomerID: {}", request.getId(), customer.getId());

            // 6. Response
            CustomerResponseDTO customerDto = new CustomerResponseDTO(
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhone(),
                    carDetails,
                    insurance,
                    bank
            );

            logger.info("Process completed successfully for customer: {}", customer.getEmail());
            return ServiceResponse.success(customerDto);

        } catch (Exception exception) {
            logger.error("Exception while processing customer request | Email: {}, Error: {}", dto.getEmail(), exception.getMessage(), exception);
            return ServiceResponse.error("Failed to perform request", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}