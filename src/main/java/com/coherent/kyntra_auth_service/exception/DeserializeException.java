package com.coherent.kyntra_auth_service.exception;

public class DeserializeException extends RuntimeException{

    public DeserializeException(String key , Exception exception){
        super(key,exception);
    }
}
