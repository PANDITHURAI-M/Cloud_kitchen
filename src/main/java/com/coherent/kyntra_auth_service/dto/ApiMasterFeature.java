package com.coherent.kyntra_auth_service.dto;

public interface ApiMasterFeature {

    Integer getPermissionsId();

    Integer getFeatureFlagId();

     String getApiPath();

     String getMethod();

    String getFeatureKey();

    String getFeatureDataType();
}
