package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ClientSubscriptionPlanMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

public interface ClientSubscriptionMappingService {

    ResponseEntity<@NonNull BaseResponse<String>>  createClientSubscription(ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto);

    ResponseEntity<@NonNull BaseResponse<String>>updateClientSubscription(ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto);

    ResponseEntity<@NonNull BaseResponse<String>> deleteClientSubscription(Long id);

    ResponseEntity<@NonNull BaseResponse<ClientSubscriptionPlanMappingDto>>  getClientSubscription(Long clientSubscriptionId);
}
