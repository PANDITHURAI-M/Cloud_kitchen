package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPermissionMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SubscriptionPermissionMappingService {


    ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionPermission(SubscriptionPermissionMappingDto subscriptionPermissionMappingDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionPermission(SubscriptionPermissionMappingDto subscriptionPermissionMappingDto);

    ResponseEntity<@NonNull BaseResponse<SubscriptionPermissionMappingDto>>  getSubscriptionPermission(Long id);

    ResponseEntity<@NonNull BaseResponse<PageResponse<List<SubscriptionPermissionMappingDto>, CountDto>>>  getAllSubscriptionPermission(int page, int size);

    ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionPermission(Long id);


}
