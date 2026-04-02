package com.coherent.kyntra_auth_service.util;

import lombok.Getter;

@Getter
public enum ErrorCode {

    DAILY_ORDER_LIMIT(400,"You have reached your daily 100 order limit. Upgrade to Basic/Premium");

    private final int status;

    private final String message;


    ErrorCode(int status , String message){

        this.status = status;
        this.message = message;
    }
}
