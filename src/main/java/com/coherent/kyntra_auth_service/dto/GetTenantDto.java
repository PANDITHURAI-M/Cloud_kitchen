package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class GetTenantDto {

    private Long id;
    private String tenantName;
    private String tenantCode;
    private long clientId;
    private String outletType;
    private String email;
    private String phoneNumber;
    private String alternatePhoneNumber;
    private String addressLine;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String fssaiNo;
    private String gstNumber;
    private Map<String, String> operatingHours;
    private String foodType;
    private String status;
    private Boolean isDeliveryEnabled;
    private Boolean isTakeawayEnabled;
    private LocalDateTime updatedAt;
    private Long updatedBy;
    private Long createdBy;
    private LocalDateTime createdAt;
    private List<GetTenantSetupDto> tenantSetupDtoList;

}
