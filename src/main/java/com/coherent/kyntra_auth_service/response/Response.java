package com.coherent.kyntra_auth_service.response;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Response<T> {

    private String status;

    private T message;

    public Response(){

    }
    public Response(String status , T message){
        this.status=status;
        this.message=message;
    }
}
