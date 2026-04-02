package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRoleDto {

    private Long id;
    private  Long userId;
    private Long  roleId;
    private Long clientId;
    private Long tenantId;

}
