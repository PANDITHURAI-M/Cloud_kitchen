package com.coherent.kyntra_auth_service.util;

import lombok.Getter;

@Getter
public enum Status {

    ACTIVE("ACTIVE"),INACTIVE("INACTIVE"),SUSPENDED("SUSPENDED");

    private final String value;

     Status(String value){
        this.value=value;
    }
}
