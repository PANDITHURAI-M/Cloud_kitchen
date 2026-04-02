package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateAggregatorPartnersDto {

    private Long id;
    private String name;
    private String apiKey;
    private String apiEndPoint;
    private String apiAuthType;
    private BigDecimal commissionPercentage;
    private Long tenantId;
    private Long clientId;
}
