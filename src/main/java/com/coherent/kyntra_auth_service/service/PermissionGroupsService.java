package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.PermissionGroupsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PermissionGroupsService {

    ResponseEntity<@NonNull BaseResponse<String>>  createPermissionGroup(PermissionGroupsDto permissionGroupsDto);

    ResponseEntity<@NonNull BaseResponse<String>>  updatePermissionGroup(PermissionGroupsDto permissionGroupsDto);

    ResponseEntity<@NonNull BaseResponse<PermissionGroupsDto>>  getPermissionGroup(Long id);

    ResponseEntity<@NonNull BaseResponse<List<PermissionGroupsDto>>>  getAllPermissionGroup();

    ResponseEntity<@NonNull BaseResponse<String>>  deletePermissionGroup(Long id);

}
