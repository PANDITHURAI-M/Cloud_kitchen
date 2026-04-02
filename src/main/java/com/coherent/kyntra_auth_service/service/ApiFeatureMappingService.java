package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ApiFeatureMappingDto;

import java.util.List;

public interface ApiFeatureMappingService {

    String createApiFeature(ApiFeatureMappingDto apiFeatureMappingDto);

    String updateApiFeature(ApiFeatureMappingDto apiFeatureMappingDto);

    ApiFeatureMappingDto getApiFeature(Long id);

    List<ApiFeatureMappingDto> getAllFeature();

    String deleteApiFeature(Long id);
}
