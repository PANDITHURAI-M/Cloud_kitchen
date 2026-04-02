package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.enums.SsoProvider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;

    @Column(name = "email",unique = true)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "sso_provider")
    private SsoProvider ssoProvider;

    @Column(name = "sso_provider_subject")
    private String ssoProviderSubject;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "is_email_verified")
    private Boolean isEmailVerified=Boolean.FALSE;

    @Column(name = "is_phone_verified")
    private Boolean isPhoneVerified=Boolean.FALSE;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "last_login_ip")
    private String lastLoginIp;

    @Column(name = "two_factor_enabled")
    private Boolean twoFactorEnabled=Boolean.FALSE;

    @Column(name = "two_factor_secret")
    private String twoFactorSecret;

    @Column(name = "account_locked_until")
    private LocalDateTime accountLockedUntil;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "otp")
    private String otp;

    @Column(name = "expiry_time")
    private LocalDateTime expiryTime;

    @Column(name = "otp_verified")
    private Boolean otpVerified;

    @Column(name="status")
    private String status;

    @Column(name = "updated_by")
    private Long updatedBy;

    @Column(name = "is_deleted")
    private Boolean isDeleted;

    @Column(name = "failed_login_attempts", nullable = false, columnDefinition = "integer default 0")
    private Integer failedLoginAttempts = 0;

    public void setFailedLoginAttempts(Integer failedLoginAttempts) {
        this.failedLoginAttempts = (failedLoginAttempts == null) ? 0 : failedLoginAttempts;
    }

    @PrePersist
    @PreUpdate
    private void ensureDefaults() {
        if (this.failedLoginAttempts == null) {
            this.failedLoginAttempts = 0;
        }
    }
}
