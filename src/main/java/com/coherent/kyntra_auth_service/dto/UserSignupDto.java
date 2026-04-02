package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserSignupDto {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String ssoProviderSubject;
    private String phoneNumber;
    private String lastLoginIp;
    private String twoFactorSecret;
    private String status;

    private Long roleId;
    private Long clientId;
    private Long tenantId;

}
