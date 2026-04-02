package com.coherent.kyntra_auth_service.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RefreshTokenResponse {

    private String status;
    private String message;
    private TokenResponse tokenResponse;
}
