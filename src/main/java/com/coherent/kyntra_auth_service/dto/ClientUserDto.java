package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientUserDto {

    private String email;
    private String passwordHash;
    private String ssoProvider;
}
