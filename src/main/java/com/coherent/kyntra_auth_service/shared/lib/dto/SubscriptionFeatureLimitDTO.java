package com.coherent.kyntra_auth_service.shared.lib.dto;

import lombok.Data;

@Data
public class SubscriptionFeatureLimitDTO {
    private Long subscriptionPlanId;
    private String featureLimitValue;
    private Long featureFlagId;
    private Long clientId;


}
