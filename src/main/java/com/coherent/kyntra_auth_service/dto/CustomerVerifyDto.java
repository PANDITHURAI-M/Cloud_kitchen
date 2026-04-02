package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerVerifyDto {

    private String phoneNumber;
    private Long otp;
}
