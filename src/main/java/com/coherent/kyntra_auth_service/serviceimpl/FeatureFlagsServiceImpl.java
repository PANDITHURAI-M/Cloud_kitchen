package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.enums.FeatureDataType;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.FeatureFlagRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.FeatureFlagService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class FeatureFlagsServiceImpl implements FeatureFlagService {

    private static final Logger log = LoggerFactory.getLogger(FeatureFlagsServiceImpl.class);

    private final FeatureFlagRepository featureFlagRepository;

    private final UsersRepository usersRepository;

    public FeatureFlagsServiceImpl(FeatureFlagRepository featureFlagRepository, UsersRepository usersRepository) {
        this.featureFlagRepository = featureFlagRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createFeatureFlag(FeatureFlagDto featureFlagDto) {

        log.info("Feature Flag Creating Method Started...");

        validateFeatureFlagDto(featureFlagDto);

        FeatureFlags featureFlags = new FeatureFlags();
        featureFlags.setFeatureName(featureFlagDto.getFeatureName());
        featureFlags.setCategory(featureFlagDto.getCategory());
        featureFlags.setFeatureKey(featureFlagDto.getFeatureKey());
        featureFlags.setDescription(featureFlagDto.getDescription());
        featureFlags.setCreatedAt(LocalDateTime.now());
        featureFlags.setUpdatedAt(LocalDateTime.now());
        featureFlags.setIsGlobalEnabled(null);

        featureFlags.setFeatureDataType(FeatureDataType.valueOf(featureFlagDto.getFeatureDataType()));
        featureFlags.setIsActive(true);
        Users dbUser = usersRepository.findByIdAndIsActiveTrue(featureFlagDto.getCreatedById())
                .orElseThrow(() -> new UserNotFoundException("User not found for the id :" + featureFlags.getCreatedBy()));
        featureFlags.setCreatedBy(dbUser);
        featureFlags.setUpdatedBy(dbUser);
        featureFlagRepository.save(featureFlags);

        log.info("Feature Flag Creating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.FEATURE + CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }


    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateFeatureFlags(FeatureFlagDto featureFlagDto) {

        log.info("Feature Flag Updating Method Started...");

        validateFeatureFlagDto(featureFlagDto);

        FeatureFlags dbFeatureFlags = featureFlagRepository.findByIdAndIsActiveTrue(featureFlagDto.getId())
                .orElseThrow(() -> new IdNotFoundException("Feature Flag id must not be null!"));

        dbFeatureFlags.setFeatureName(featureFlagDto.getFeatureName());
        dbFeatureFlags.setCategory(featureFlagDto.getCategory());
        dbFeatureFlags.setFeatureKey(featureFlagDto.getFeatureKey());
        dbFeatureFlags.setDescription(featureFlagDto.getDescription());
        dbFeatureFlags.setUpdatedAt(LocalDateTime.now());
        dbFeatureFlags.setIsGlobalEnabled(null);
        dbFeatureFlags.setFeatureDataType(FeatureDataType.valueOf(featureFlagDto.getFeatureDataType()));

        Users dbUser = usersRepository.findById(featureFlagDto.getCreatedById())
                .orElseThrow(() -> new UserNotFoundException("User not found for the id :" + featureFlagDto.getCreatedById()));
        dbFeatureFlags.setUpdatedBy(dbUser);
        featureFlagRepository.save(dbFeatureFlags);

        log.info("Feature Flag Updating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.FEATURE + CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteFeatureFlags(Long featureId) {

        log.info("Feature Flags Deleting Method Started...");

        validateFeatureId(featureId);
        FeatureFlags dbFeatureFlags = featureFlagRepository.findByIdAndIsActiveTrue(featureId)
                .orElseThrow(() -> new IdNotFoundException("Feature Flag id must not be null "));
        dbFeatureFlags.setIsActive(true);
        featureFlagRepository.save(dbFeatureFlags);

        log.info("Feature Flags Deleting Method Ended...");


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.FEATURE + CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<FeatureFlagDto>> getFeatureFlags(Long featureId) {

        log.info("Get Feature Flag Method Started...");

        validateFeatureId(featureId);

        FeatureFlags dbFeatureFlags = featureFlagRepository.findByIdAndIsActiveTrue(featureId)
                .orElseThrow(() -> new IdNotFoundException("Feature Flag id must not be null "));
        FeatureFlagDto flagDto = new FeatureFlagDto();

        if (Boolean.TRUE == dbFeatureFlags.getIsActive()) {
            flagDto.setId(dbFeatureFlags.getId());
            flagDto.setFeatureName(dbFeatureFlags.getFeatureName());
            flagDto.setCategory(dbFeatureFlags.getCategory());
            flagDto.setFeatureKey(dbFeatureFlags.getFeatureKey());
            flagDto.setDescription(dbFeatureFlags.getDescription());
            flagDto.setCreatedAt(dbFeatureFlags.getCreatedAt());
            flagDto.setUpdatedAt(dbFeatureFlags.getUpdatedAt());
            flagDto.setIsGlobalEnabled(dbFeatureFlags.getIsGlobalEnabled());
            flagDto.setFeatureDataType(dbFeatureFlags.getFeatureDataType().toString());

            flagDto.setCreatedById(dbFeatureFlags.getCreatedBy().getId());
            flagDto.setUpdatedById(dbFeatureFlags.getUpdatedBy().getId());
        }

        log.info("Get Feature Flag Method Ended...");

        BaseResponse<FeatureFlagDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, flagDto);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<FeatureFlagDto>>> getAllFeatures() {

        log.info("Get All Feature Flags Method Started...");

        List<FeatureFlagDto> result = new ArrayList<>();
        List<FeatureFlags> dbList = featureFlagRepository.findAll();
        if (dbList.isEmpty()) {
            throw new NullCheckException("Db Returns Null");
        }

        for (FeatureFlags dbFeatureFlags : dbList) {
            if (Boolean.TRUE == dbFeatureFlags.getIsActive()) {
                FeatureFlagDto flagDto = new FeatureFlagDto();
                flagDto.setId(dbFeatureFlags.getId());
                flagDto.setFeatureName(dbFeatureFlags.getFeatureName());
                flagDto.setCategory(dbFeatureFlags.getCategory());
                flagDto.setFeatureKey(dbFeatureFlags.getFeatureKey());
                flagDto.setDescription(dbFeatureFlags.getDescription());
                flagDto.setCreatedAt(dbFeatureFlags.getCreatedAt());
                flagDto.setUpdatedAt(dbFeatureFlags.getUpdatedAt());
                flagDto.setIsGlobalEnabled(dbFeatureFlags.getIsGlobalEnabled());
                flagDto.setFeatureDataType(dbFeatureFlags.getFeatureDataType().toString());
                flagDto.setCreatedById(dbFeatureFlags.getCreatedBy().getId());
                flagDto.setUpdatedById(dbFeatureFlags.getUpdatedBy().getId());
                result.add(flagDto);
            }
        }


        log.info("Get All Feature Flags Method Ended...");


        BaseResponse<List<FeatureFlagDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, result);
        return ResponseEntity.ok(response);

    }

    private void validateFeatureId(Long featureId) {
        if (featureId == null) {
            log.error("Feature Id must not be null ");
            throw new NullCheckException("Feature Id must not be null");
        }
    }

    private void validateFeatureFlagDto(FeatureFlagDto featureFlagDto) {

        if (featureFlagDto == null) {
            log.error("Feature flag must not be null ");
            throw new NullCheckException("Feature flag must not be null");
        }

        if (featureFlagDto.getUpdatedById() == null || featureFlagDto.getCreatedById() == null) {
            log.error("User must not be null");
            throw new NullCheckException("User must not be null");
        }
    }


}
