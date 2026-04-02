package com.coherent.kyntra_auth_service.enums;

import lombok.Getter;


@Getter
public enum AuthResponseType {

    SUCCESS("SUCCESS","login Successful"),
    FAILURE("FAILURE","Invalid username or password"),
    BLOCKED("BLOCKED","Tenant subscription expired. Please renew to continue"),
    REFRESH_SUCCESS("SUCCESS","Token refreshed successfully"),
    TOKEN_REFRESH_INVALID("UNAUTHORIZED","Refresh token expired or invalid. Please login again");


    private final String status;

    private final String message;

    AuthResponseType(String status,String message) {
        this.status = status;

        this.message=message;
    }
}
