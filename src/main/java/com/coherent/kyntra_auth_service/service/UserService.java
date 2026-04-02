package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    ResponseEntity<CommonResponse> saveUser(UserSignupDto userSignupDto);

    ResponseEntity<CommonResponse> updateUser(UserUpdateDto userUpdateDto);


    BaseResponse<GetUserDto>  getById(Long id);

  BaseResponse<PageResponse<List<ClientAndTenantDto>,CountDto>> getAllList(Integer pageNumber , Integer pageSize , String search, String status, String type);

    ResponseEntity<CommonResponse> deleteUser(Long id);

    BaseResponse<String> customerSignUp(CustomerSignUpDto customerSignUpDto);

    BaseResponse<String> sendHi();

    BaseResponse<String> sendHello();

    BaseResponse<PageResponse<List<GetUserDto>,CountDto>> getAllUser(Integer pageNumber , Integer pageSize , String search);

    BaseResponse<List<RoleDto>> roleList();

    BaseResponse<List<ClientListDto>> clientList();

    BaseResponse<List<TenantListDto>> tenantList();

    BaseResponse<DashboardCountDto> getDashboardCounts();
}
