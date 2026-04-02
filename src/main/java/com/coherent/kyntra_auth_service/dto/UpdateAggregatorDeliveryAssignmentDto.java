package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
public class UpdateAggregatorDeliveryAssignmentDto {

    private Long id;
    private Long orderId;
    private Long aggregatorPartnersId;
    private String aggregatorOrderId;
    private BigDecimal commissionAmount;
    private String requestStatus;
    private String riderName;
    private String trackingLink;

}
