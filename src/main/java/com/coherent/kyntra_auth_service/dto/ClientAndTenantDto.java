package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientAndTenantDto {


    private Long id;
    private String firstName;
    private String lastName;
    private String clientName;
    private String tenantName;
    private String status;
    private String role;
    private String email;
    private String phoneNumber;
    private String createdAt;

}
