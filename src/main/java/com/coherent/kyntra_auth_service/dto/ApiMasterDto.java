package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiMasterDto {

    private long id;

    private Long permissionId;

    private String apiPath;

    private String method;

    private String description;

}
