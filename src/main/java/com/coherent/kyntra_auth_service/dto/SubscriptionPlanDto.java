package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SubscriptionPlanDto {

    private long id;

    private String planName;

    private String planCode;

    private String description;

    private double pricePerMonth;

    private double pricePerYear;

    private String currency;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdById;

    private Long updatedById;


}
