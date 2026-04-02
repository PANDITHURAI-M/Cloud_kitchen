package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateUserRoleDto;
import com.coherent.kyntra_auth_service.dto.GetUserRoleDto;
import com.coherent.kyntra_auth_service.dto.UpdateUserRoleDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserRoleService {
    ResponseEntity<CommonResponse> saveUserRole(CreateUserRoleDto createUserRoleDto);


    ResponseEntity<CommonResponse> updateUserRole(UpdateUserRoleDto updateUserRoleDto);

    BaseResponse<List<GetUserRoleDto>> getUserRoleByUserId(Long id);

    BaseResponse<PageResponse<List<GetUserRoleDto>, CountDto>> getAllUserRole(int page, int size);

    ResponseEntity<CommonResponse> deleteByUserRole(Long id);
}
