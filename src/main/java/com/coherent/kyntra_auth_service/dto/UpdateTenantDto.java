package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class UpdateTenantDto {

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

    private List<TenantSetupDto> tenantSetupDtoList;
}
