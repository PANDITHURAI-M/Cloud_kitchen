package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserRoleResponseDto {

    private String roleName;
    private Long tenantId;
    private Long clientId;

    private List<PermissionResponseDto> permissions;
}
