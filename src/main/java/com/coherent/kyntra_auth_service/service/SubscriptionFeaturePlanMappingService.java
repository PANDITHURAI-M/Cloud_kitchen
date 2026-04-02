package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.FeatureFlagCountDTo;
import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionFeatureMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SubscriptionFeaturePlanMappingService {

    ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionFeature(SubscriptionFeatureMappingDto mapping);

    ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionFeature(SubscriptionFeatureMappingDto mapping);

    ResponseEntity<@NonNull BaseResponse<SubscriptionFeatureMappingDto>>  getSubscriptionFeature(Long id);

    ResponseEntity<BaseResponse<PageResponse<List<FeatureFlagDto>, FeatureFlagCountDTo>>> getFeatureFlagsBySubscriptionPlanId(Long id, int page , int size);

    ResponseEntity<@NonNull BaseResponse<List<SubscriptionFeatureMappingDto>>>  getAllSubscriptionFeatures();

    ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionFeature(Long id);
}
