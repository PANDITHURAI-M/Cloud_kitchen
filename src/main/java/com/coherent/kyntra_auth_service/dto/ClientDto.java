package com.coherent.kyntra_auth_service.dto;


import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class ClientDto {

    private Long id;

    private String clientName;

    private String clientTypeId;

    private String businessName;

    private String businessRegistrationNumber;

    private String email;

    private String phoneNumber;

    private String alternatePhoneNumber;

    private String address;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private String taxId;

    private String logoUrl;

    private String status;

    private Boolean onBoardingCompleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdBy;

    private Long updatedBy;
}
