package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.SubscriptionModuleMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SubscriptionModuleMappingService {

    ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionModule(SubscriptionModuleMappingDto subscriptionModuleMappingDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionModule(SubscriptionModuleMappingDto subscriptionModuleMappingDto);

    ResponseEntity<@NonNull BaseResponse<SubscriptionModuleMappingDto>>  getSubscriptionModule(Long id);

    ResponseEntity<@NonNull BaseResponse<List<SubscriptionModuleMappingDto>>>  getAllSubscriptionModule();

    ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionModule(Long id);


}
