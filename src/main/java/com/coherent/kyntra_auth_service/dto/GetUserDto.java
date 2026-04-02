package com.coherent.kyntra_auth_service.dto;

import com.coherent.kyntra_auth_service.enums.SsoProvider;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GetUserDto {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private SsoProvider ssoProvider;
    private String ssoProviderSubject;
    private String phoneNumber;
    private String profileImageUrl;
    private Boolean isActive;
    private Boolean isEmailVerified;
    private Boolean isPhoneVerified;
    private LocalDateTime lastLoginAt;
    private String lastLoginIp;
    private Boolean twoFactorEnabled;
    private String twoFactorSecret;
    private int failedLoginAttempts;
    private LocalDateTime  accountLockedUntil;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Boolean isDeleted;
}
