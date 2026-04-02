package com.coherent.kyntra_auth_service.shared.lib.dto;


public interface ApiFeatureDTO {

    Long getPermissionId();
    Long getFeatureFlagId();
    String getApiPath();
    String getMethod();
    String getFeatureKey();
    String getFeatureDataType();
}
