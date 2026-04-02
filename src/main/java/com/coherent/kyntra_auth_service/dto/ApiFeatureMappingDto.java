package com.coherent.kyntra_auth_service.dto;

import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.model.Permissions;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiFeatureMappingDto {

    private long id;

    private Permissions permissionId;

    private FeatureFlags featureFlagId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
