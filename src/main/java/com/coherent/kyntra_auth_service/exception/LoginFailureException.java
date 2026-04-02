package com.coherent.kyntra_auth_service.exception;

public class LoginFailureException extends RuntimeException{

    public LoginFailureException(String message){
        super(message);
    }
}
