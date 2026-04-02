package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ClientSignUpDto {

    private String clientName;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String postalCode;
    private String businessRegistrationNumber;
    private ClientUserDto clientUserDto;

}
