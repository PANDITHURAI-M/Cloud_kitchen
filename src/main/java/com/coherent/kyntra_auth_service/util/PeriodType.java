package com.coherent.kyntra_auth_service.util;

import lombok.Getter;

public enum PeriodType {

    DAILY("daily")
    ,MONTHLY("monthly")
    ,YEARLY("yearly");

    @Getter
    private final String value;

    PeriodType(String value){

        this.value=value;
    }
}
