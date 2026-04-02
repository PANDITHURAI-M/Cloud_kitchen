package com.coherent.kyntra_auth_service.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerLoginResponse<T> {

    private String accessToken;
    private String refreshToken;
    private String status;
    private String message;
    private T data ;
}
