package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private Long id ;
    private String email;
    private String role;
    private Long clientId;
    private Long tenantId;
    private Long featureFlagId;
}
