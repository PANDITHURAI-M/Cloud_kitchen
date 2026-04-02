package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.PermissionsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PermissionsService {

    ResponseEntity<@NonNull BaseResponse<String>> createPermission(PermissionsDto permissionsDto);

    ResponseEntity<@NonNull BaseResponse<String>> updatePermission(PermissionsDto permissionsDto);

    ResponseEntity<@NonNull BaseResponse<PermissionsDto>> getPermission(Long id);

    ResponseEntity<@NonNull BaseResponse<List<PermissionsDto>>>  getAllPermission();

    ResponseEntity<@NonNull BaseResponse<String>> deletePermission(Long id);
}
