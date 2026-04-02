package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CustomerLoginDto;
import com.coherent.kyntra_auth_service.dto.CustomerRegisterDto;
import com.coherent.kyntra_auth_service.dto.CustomerVerifyDto;
import com.coherent.kyntra_auth_service.exception.InvalidOtpException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.model.Customer;
import com.coherent.kyntra_auth_service.repository.CustomerRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;

import com.coherent.kyntra_auth_service.response.TokenResponse;
import com.coherent.kyntra_auth_service.service.CustomerService;

import com.coherent.kyntra_auth_service.util.CustomerJwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Service
public class
 CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    private final CustomerJwtUtil customerJwtUtil;

    private static final SecureRandom secureRandom = new SecureRandom();

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerJwtUtil customerJwtUtil) {
        this.customerRepository = customerRepository;
        this.customerJwtUtil = customerJwtUtil;
    }

    @Override
    public ResponseEntity<CommonResponse> registerCustomer(CustomerRegisterDto customerRegisterDto) {

        if(customerRegisterDto==null){
            throw new NullCheckException("Customer register should not be null");
        }

        if(customerRegisterDto.getFirstName()==null){
            throw new NullCheckException("First name should not be null ");
        }

        if(customerRegisterDto.getLastName()==null){
            throw new NullCheckException("Last name should not be null");
        }

        if(customerRegisterDto.getPhoneNumber()==null){
            throw new NullCheckException("PhoneNumber should not be null");
        }

        if(customerRegisterDto.getEmail()==null){
            throw new NullCheckException("Email should not be null");
        }

        Customer customer=new Customer();
        customer.setFirstName(customerRegisterDto.getFirstName());
        customer.setLastName(customerRegisterDto.getLastName());
        customer.setEmail(customerRegisterDto.getEmail());
        customer.setPhoneNumber(customerRegisterDto.getPhoneNumber());
        customer.setAddress(customerRegisterDto.getAddress());
        customer.setCity(customerRegisterDto.getCity());
        customer.setState(customerRegisterDto.getState());
        customer.setCountry(customerRegisterDto.getCountry());
        customer.setPinCode(customerRegisterDto.getPinCode());
        customer.setIsActive(true);
        customer.setIsDeleted(false);
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());


        customerRepository.save(customer);

        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage(CommonConstants.STATUS_MESSAGE);
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS_CODE);

        return ResponseEntity.ok(commonResponse);



    }


    @Override
    public long     loginCustomer(CustomerLoginDto customerLoginDto) {


        if(customerLoginDto.getPhoneNumber()==null){
            throw new NullCheckException("PhoneNumber should not be null");
        }
        Customer customer=customerRepository.findByPhoneNumber(customerLoginDto.getPhoneNumber())
                .orElseThrow(()->  new NullCheckException("phone number not found"));

        long otp = 100000L + secureRandom.nextInt(900000);

        customer.setOtp(otp);
        customerRepository.save(customer);

       return otp;
        }


    @Override
    public ResponseEntity<BaseResponse<Map<String,String>>> verifyOtp(CustomerVerifyDto customerVerifyDto) {

        Customer customer=customerRepository.findByPhoneNumber(customerVerifyDto.getPhoneNumber())
                .orElseThrow(()-> new NullCheckException("Phone number should not be null"));

        if(customerVerifyDto.getOtp()==null){
            throw new NullCheckException("otp should not be null");
        }
        if(customer.getOtp()==null){
            throw new NullCheckException("otp should not be null");
        }

        if(!customer.getOtp().equals(customerVerifyDto.getOtp())){
            throw new InvalidOtpException("Invalid Otp");
        }

        customer.setOtp(null);
        customerRepository.save(customer);

        TokenResponse tokenResponse = customerJwtUtil.generateToken(customer);

        BaseResponse<Map<String,String>> response = new BaseResponse<>();
        Map<String,String> responseMap = new HashMap<>();
        responseMap.put("accessToken", tokenResponse.getAccessToken());
        responseMap.put("refreshToken", tokenResponse.getRefreshToken());
        response.setMessage("Login Successfully");
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        response.setData(responseMap);

        return ResponseEntity.ok(response);
    }


}

