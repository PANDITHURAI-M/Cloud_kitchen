package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class FeatureFlagDto {
    private long id;

    private String featureKey;

    private String featureName;

    private String description;

    private String featureDataType;

    private String category;

    private Boolean isGlobalEnabled;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdById;

    private Long updatedById;



}
