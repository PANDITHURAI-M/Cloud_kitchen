package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CustomerLoginDto;
import com.coherent.kyntra_auth_service.dto.CustomerRegisterDto;
import com.coherent.kyntra_auth_service.dto.CustomerVerifyDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")

public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/customer")
    public ResponseEntity<CommonResponse> registerCustomer(@RequestBody CustomerRegisterDto customerRegisterDto){
        return customerService.registerCustomer(customerRegisterDto);

    }

    @PostMapping("/phone/send-otp")

    public Map<String,Long> loginCustomer(@RequestBody CustomerLoginDto customerLoginDto){
        return Map.of("Otp",customerService.loginCustomer(customerLoginDto));
    }

    @PostMapping("/phone/verify")

    public ResponseEntity<BaseResponse<Map<String,String>>> verifyOtp(@RequestBody CustomerVerifyDto customerVerifyDto){
        return  customerService.verifyOtp(customerVerifyDto);
    }


}
