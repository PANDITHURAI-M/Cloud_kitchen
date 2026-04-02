package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PermissionsDto {

    private long id;

    private String permissionName;

    private String permissionCode;

    private Long modulesId;

    private Long groupsId;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long createdBy;

    private Long updatedBy;

}
