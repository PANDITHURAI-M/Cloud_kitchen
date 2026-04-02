package com.coherent.kyntra_auth_service.dto;


import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class SubscriptionModuleMappingDto {

    private Long id;

    private Long subscriptionPlanId;

    private Long moduleId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdBy;

    private Long updatedBy;


}
