package com.coherent.kyntra_auth_service.enums;

import lombok.Getter;
@Getter
public enum ClientType {

    INDIVIDUAL("INDIVIDUAL"),COMPANY("COMPANY"),RESTAURANT("RESTAURANT");

    @Getter
    private final String value;

    ClientType(String value){
        this.value=value;
    }
}
