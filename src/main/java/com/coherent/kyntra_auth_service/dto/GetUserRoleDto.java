package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class GetUserRoleDto {

    private Long id;
    private Long userId;
    private Long roleId;
    private Long clientId;
    private Long tenantId;
    private LocalDateTime createdAt;
    private Long createdBy;
    private LocalDateTime updatedAt;
    private Long updatedBy;
    private Boolean isDeleted;


}
