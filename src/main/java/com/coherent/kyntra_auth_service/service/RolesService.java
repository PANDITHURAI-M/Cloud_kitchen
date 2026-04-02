package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.RolesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface RolesService {

    ResponseEntity<@NonNull BaseResponse<String>> createRoles(RolesDto rolesDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateRoles(RolesDto rolesDto);

    ResponseEntity<@NonNull BaseResponse<RolesDto>>  getRoles(Long id);

    ResponseEntity<@NonNull BaseResponse<PageResponse<List<RolesDto>, CountDto>>>  getAllRoles(int page, int size, String search);

    ResponseEntity<@NonNull BaseResponse<String>>  deleteRoles(Long id);
}
