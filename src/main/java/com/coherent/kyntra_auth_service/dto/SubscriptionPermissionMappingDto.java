package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
public class SubscriptionPermissionMappingDto {


    private long id;

    private Long subscriptionPlanId;

    private Long permissionId;

    private Long moduleMappingId;

    private Boolean isEnabled;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdBy;

    private Long updatedBy;

}
