package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetTenantSetupDto {

    private Long id;
    private String setupCode;
    private String setupDescription;
    private String value;
    private Long tenantId;
}
