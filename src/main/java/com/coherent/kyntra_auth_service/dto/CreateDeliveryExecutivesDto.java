package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class CreateDeliveryExecutivesDto {

    private String  availabilityStatus;
    private String vehicleType;
    private String vehicleNumber;
    private String licenseNumber;
    private String aadharNumber;
    private double currentLatitude;
    private double currentLongitude;
    private LocalDateTime lastLocationUpdate;
    private Long userId;
    private Long clientId;
    private Long tenantId;

}


