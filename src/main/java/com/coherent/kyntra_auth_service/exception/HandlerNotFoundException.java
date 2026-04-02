package com.coherent.kyntra_auth_service.exception;

public class HandlerNotFoundException extends RuntimeException{

    public HandlerNotFoundException(String message){
        super(message);
    }
}
