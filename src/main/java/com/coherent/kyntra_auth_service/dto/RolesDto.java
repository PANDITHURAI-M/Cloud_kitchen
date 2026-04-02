package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RolesDto {

    private long id;

    private String roleName;

    private String roleCode;

    private String description;

    private String roleType;

    private Long tenantId;

    private Long clientId;

    private String roleScope;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdBy;

    private Long updatedBy;

}
