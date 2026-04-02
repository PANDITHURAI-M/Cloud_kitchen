package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class GetAggregatePartnersDto {

    private Long id;
    private String name;
    private String apiKey;
    private String apiEndPoint;
    private String apiAuthType;
    private BigDecimal commissionPercentage;
    private Long tenantId;
    private Long clientId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Boolean isActive;
}
