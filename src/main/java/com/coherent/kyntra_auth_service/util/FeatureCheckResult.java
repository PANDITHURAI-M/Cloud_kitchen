package com.coherent.kyntra_auth_service.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FeatureCheckResult {

    private boolean allowed;

    private String message;

    public static FeatureCheckResult allow(){
        return new FeatureCheckResult(true,"Allowed");
    }

    public static FeatureCheckResult deny(String message){
        return new FeatureCheckResult(false,message);
    }

}
