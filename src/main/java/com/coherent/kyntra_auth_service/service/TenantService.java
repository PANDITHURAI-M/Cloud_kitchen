package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetTenantDto;
import com.coherent.kyntra_auth_service.dto.TenantsDto;
import com.coherent.kyntra_auth_service.dto.UpdateTenantDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface TenantService {
    ResponseEntity<CommonResponse> createTenant(TenantsDto tenantsDto);

    ResponseEntity<CommonResponse> updateTenant(UpdateTenantDto updateTenantDto);

    BaseResponse<GetTenantDto> getTenants(Long id);

    BaseResponse<PageResponse<List<GetTenantDto>, CountDto>> getAllTenants(Integer pageNumber, Integer pageSize, String search);

    ResponseEntity<CommonResponse> deleteTenants(Long id);

}