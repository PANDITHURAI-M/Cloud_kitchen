package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TenantListDto {

    private Long id;
    private String tenantName;
    private ClientListDto client;
}
