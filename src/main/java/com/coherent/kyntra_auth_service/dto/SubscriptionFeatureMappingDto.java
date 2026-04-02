package com.coherent.kyntra_auth_service.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SubscriptionFeatureMappingDto {

    private long id;

    private Long subscriptionPlanId;

    private Long featureFlagId;

    private String featureLimitValue;

    private String periodType;

    private Boolean isEnabled;

    private LocalDateTime disabledAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdById;

    private Long updatedById;
}
