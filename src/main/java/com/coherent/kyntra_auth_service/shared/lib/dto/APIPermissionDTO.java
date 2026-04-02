package com.coherent.kyntra_auth_service.shared.lib.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class APIPermissionDTO {
    private Long permissionId;
    private Long featureFlagId;
    private String apiPath;
    private String method;
    private String featureKey;
    private String featureDataType;

}
