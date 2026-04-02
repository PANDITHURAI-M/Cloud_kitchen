package com.coherent.kyntra_auth_service.exception;

public class FileUploadException extends RuntimeException{

    public FileUploadException(String message,Exception e){
        super(message,e);
    }
}
