package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ApiMasterDto;

import java.util.List;

public interface ApiMasterService {

    String createApiMaster(ApiMasterDto apiMasterDto);

    String updateApiMaster(ApiMasterDto apiMasterDto);

    ApiMasterDto getApiMaster(Long id);

    List<ApiMasterDto> getAllApiMaster();

    String deleteApiMaster(Long id);
}
