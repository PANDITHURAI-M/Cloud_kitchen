package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SeparateCreateTenantSetupDto;
import com.coherent.kyntra_auth_service.dto.SeparateTenantSetupUpdateDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SeparateTenantSetupService {
    ResponseEntity<CommonResponse> createTenantSetup(SeparateCreateTenantSetupDto separateCreateTenantSetupDto);

    ResponseEntity<CommonResponse> updateTenantSetup(SeparateTenantSetupUpdateDto separateTenantSetupUpdateDto);

    BaseResponse<PageResponse<List<SeparateCreateTenantSetupDto>, CountDto>> getall(int page, int size);

    ResponseEntity<CommonResponse> deleteTenantSetup(long id);
}
