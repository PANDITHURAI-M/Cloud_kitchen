package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.RolePermissionsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface RolePermissionService {

    ResponseEntity<@NonNull BaseResponse<String>> createRolePermission(RolePermissionsDto rolePermissionsDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateRolePermission(RolePermissionsDto rolePermissionsDto);

    ResponseEntity<@NonNull BaseResponse<RolePermissionsDto>>  getRolePermission(Long id);

    ResponseEntity<@NonNull BaseResponse<PageResponse<List<RolePermissionsDto>, CountDto>>>  getAllRolePermission(int page, int size);

    ResponseEntity<@NonNull BaseResponse<String>> deleteRolePermission(Long id);
}
