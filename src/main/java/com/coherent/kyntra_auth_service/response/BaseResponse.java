package com.coherent.kyntra_auth_service.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse <T>{

    private int status;
    private String message;
    private T data;
}
