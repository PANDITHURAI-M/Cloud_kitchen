package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface FeatureFlagService {

    ResponseEntity<@NonNull BaseResponse<String>> createFeatureFlag(FeatureFlagDto featureFlagDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateFeatureFlags(FeatureFlagDto featureFlagsDto);

    ResponseEntity<@NonNull BaseResponse<String>> deleteFeatureFlags(Long featureId);

    ResponseEntity<@NonNull BaseResponse<FeatureFlagDto>>  getFeatureFlags(Long featureId);

    ResponseEntity<@NonNull BaseResponse<List<FeatureFlagDto>>>  getAllFeatures();

}
