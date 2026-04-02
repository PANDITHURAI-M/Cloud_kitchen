package com.coherent.kyntra_auth_service.service;


import com.coherent.kyntra_auth_service.dto.CustomerLoginDto;
import com.coherent.kyntra_auth_service.dto.CustomerRegisterDto;
import com.coherent.kyntra_auth_service.dto.CustomerVerifyDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface CustomerService {
    ResponseEntity<CommonResponse> registerCustomer(CustomerRegisterDto customerRegisterDto);

    long loginCustomer(CustomerLoginDto customerLoginDto);

    ResponseEntity<BaseResponse<Map<String,String>>> verifyOtp(CustomerVerifyDto customerVerifyDto);
}
