package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ClientFeatureUsageDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ClientFeatureUsageService {

    ResponseEntity<@NonNull BaseResponse<String>> createClientUsage(ClientFeatureUsageDto clientFeatureUsageDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateClientUsage(ClientFeatureUsageDto clientFeatureUsageDto);

    ResponseEntity<@NonNull BaseResponse<ClientFeatureUsageDto>>   getClientUsage(Long id);

    ResponseEntity<@NonNull BaseResponse<List<ClientFeatureUsageDto>>>   getAll();

    ResponseEntity<@NonNull BaseResponse<String>> deleteClientUsage(Long id);

}
