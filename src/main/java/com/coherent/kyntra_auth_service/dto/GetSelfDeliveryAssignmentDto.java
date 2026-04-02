package com.coherent.kyntra_auth_service.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GetSelfDeliveryAssignmentDto {

    private Long id;
    private Long  orderId;
    private Long deliveryExecutiveId;
    private String currentStatus;
    private LocalDateTime assignedAt;
    private LocalDateTime deliveredAt;
    private int otpCode;
    private String deliveryType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Boolean isActive;
}
