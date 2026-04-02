package com.coherent.kyntra_auth_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateDeliveryExecutivesDto {


    private Long id;
    private String availabilityStatus;
    private String vehicleType;
    private String vehicleNumber;
    private String licenseNumber;
    private String aadharNumber;
    private double currentLatitude;
    private double currentLongitude;
    private LocalDateTime lastLocationUpdate;

    @NotNull
    private Long userId;
    @NotNull
    private Long clientId;
    @NotNull
    private Long tenantId;
}