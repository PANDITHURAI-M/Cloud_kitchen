package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PermissionGroupsDto {

    private long id;

    private String groupName;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long moduleId;

    private Long createdBy;

    private Long updatedBy;

}
