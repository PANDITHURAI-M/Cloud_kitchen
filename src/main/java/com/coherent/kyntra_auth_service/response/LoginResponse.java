package com.coherent.kyntra_auth_service.response;

import com.coherent.kyntra_auth_service.dto.LoginUserResponseDto;
import com.coherent.kyntra_auth_service.enums.AuthResponseType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {

    private AuthResponseType status;
    private String message;
    private LoginUserResponseDto user;
    private TokenResponse tokenResponse;

}
