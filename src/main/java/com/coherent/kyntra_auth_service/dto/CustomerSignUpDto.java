package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerSignUpDto {

    private Long id;
    private String email;
    private String phoneNumber;
}
