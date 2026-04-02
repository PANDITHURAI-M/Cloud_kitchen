package com.coherent.kyntra_auth_service.enums;

import lombok.Getter;

@Getter
public enum FeatureCode {

    MAX_OUTLETS("MAX_OUTLETS",FeatureDataType.INTEGER),
    INVENTORY_MODULE("INVENTORY_MODULE",FeatureDataType.BOOLEAN),
    ORDER_VOLUME_LIMIT("ORDER_VOLUME_LIMIT",FeatureDataType.INTEGER),
    WALLET_LIMIT("WALLET_LIMIT",FeatureDataType.INTEGER);

    private final String value ;

    private final FeatureDataType dataType;

     FeatureCode(String value,FeatureDataType dataType){
        this.value=value;
        this.dataType=dataType;
    }
}
