package com.coherent.kyntra_auth_service.exception;

public class RefreshTokenExpiredException extends RuntimeException {

    public RefreshTokenExpiredException(String message){

        super(message);
    }



}
