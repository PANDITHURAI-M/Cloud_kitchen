package com.coherent.kyntra_auth_service.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GetDeliveryExecutivesDto {

    private Long id;
    private Long userId;
    private String vehicleType;
    private String vehicleNumber;
    private String licenseNumber;
    private String aadharNumber;
    private Boolean isVerified;
    private String  availabilityStatus;
    private double currentLatitude;
    private double currentLongitude;
    private LocalDateTime lastLocationUpdate;
    private Long clientId;
    private Long tenantId;
    private Long createdBy;
    private Long updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean isActive;
}
