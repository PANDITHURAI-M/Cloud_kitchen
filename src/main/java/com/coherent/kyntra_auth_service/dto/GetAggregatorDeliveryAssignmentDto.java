package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class GetAggregatorDeliveryAssignmentDto {

    private Long id;
    private Long orderId;
    private Long aggregatorPartnersId;
    private String aggregatorOrderId;
    private BigDecimal commissionAmount;
    private String requestStatus;
    private String riderName;
    private String trackingLink;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
}
