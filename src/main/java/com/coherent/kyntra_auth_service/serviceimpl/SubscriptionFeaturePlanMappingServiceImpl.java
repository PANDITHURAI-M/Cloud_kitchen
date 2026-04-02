package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.FeatureFlagCountDTo;
import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionFeatureMappingDto;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.model.SubscriptionFeatureMapping;
import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.repository.FeatureFlagRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionFeatureMappingRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionPlanRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionFeaturePlanMappingService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service

public class SubscriptionFeaturePlanMappingServiceImpl implements SubscriptionFeaturePlanMappingService {

    private final SubscriptionPlanRepository subscriptionPlanRepository;

    private final FeatureFlagRepository featureFlagRepository;

    private final SubscriptionFeatureMappingRepository subscriptionFeatureMappingRepository;

    private final UsersRepository usersRepository;

    private final Logger log = LoggerFactory.getLogger(SubscriptionFeaturePlanMappingServiceImpl.class);

    public SubscriptionFeaturePlanMappingServiceImpl(SubscriptionPlanRepository subscriptionPlanRepository, FeatureFlagRepository featureFlagRepository, SubscriptionFeatureMappingRepository subscriptionFeatureMappingRepository, UsersRepository usersRepository) {
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.featureFlagRepository = featureFlagRepository;
        this.subscriptionFeatureMappingRepository = subscriptionFeatureMappingRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionFeature(SubscriptionFeatureMappingDto mapping) {

        log.info("Subscription Feature Creating Method Started...");

        if(mapping==null){
            log.error(" Subscription Feature must not be null");
            throw new NullCheckException("Subscription Feature must not be null ");
        }

        if(mapping.getSubscriptionPlanId()==null){
            log.error("Subscription Plan must not be null ");
            throw new NullCheckException("Subscription Plan must not be null ");
        }

        if(mapping.getFeatureFlagId()==null){
            log.error("Feature Flag must not be null ");
            throw new NullCheckException("Feature Flag must not be null ");
        }

        if(mapping.getFeatureLimitValue()==null){
            log.error("Feature Limit Value must not be null ");
            throw new NullCheckException("Feature Limit Value must not be null ");
        }

        if(mapping.getPeriodType()==null){
            log.error("Period type must not be null ");
            throw new NullCheckException("Period type must not be null ");
        }

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(mapping.getSubscriptionPlanId())
                .orElseThrow(()-> new IdNotFoundException("Subscription Not found for the id : "+mapping.getSubscriptionPlanId()));

        FeatureFlags dbFeature = featureFlagRepository.findByIdAndIsActiveTrue(mapping.getFeatureFlagId())
                .orElseThrow(()->new IdNotFoundException("Feature not found for the id : "+mapping.getFeatureFlagId()));

        Users dbUser = usersRepository.findByIdAndIsActiveTrue(mapping.getCreatedById())
                .orElseThrow(()-> new IdNotFoundException("User Id : "+mapping.getCreatedById()+" not found "));

        SubscriptionFeatureMapping subscriptionFeatureMapping = new SubscriptionFeatureMapping();
        subscriptionFeatureMapping.setFeatureFlagId(dbFeature);
        subscriptionFeatureMapping.setCreatedBy(dbUser);
        subscriptionFeatureMapping.setUpdatedBy(dbUser);
        subscriptionFeatureMapping.setSubscriptionPlanId(dbSubscriptionPlan);
        subscriptionFeatureMapping.setCreatedAt(LocalDateTime.now());
        subscriptionFeatureMapping.setUpdatedAt(LocalDateTime.now());
        subscriptionFeatureMapping.setPeriodType(mapping.getPeriodType());
        subscriptionFeatureMapping.setFeatureLimitValue(mapping.getFeatureLimitValue());
        subscriptionFeatureMapping.setIsEnabled(true);
        subscriptionFeatureMapping.setDisabledAt(null);

        subscriptionFeatureMappingRepository.save(subscriptionFeatureMapping);

        log.info("Subscription Feature Creating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_FEATURE+CommonConstants.PLAN+CommonConstants.CREATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionFeature(SubscriptionFeatureMappingDto mapping) {

        log.info("Subscription Feature Updating Method Started...");

        if(mapping==null){
            log.error("Subscription Feature must not be null");
            throw new NullCheckException("Subscription Feature must not be null ");
        }

        if(mapping.getSubscriptionPlanId()==null){
            log.error("Subscription Plan must not be null");
            throw new NullCheckException("Subscription Plan must not be null ");
        }

        if(mapping.getFeatureFlagId()==null){
            log.error("Feature Flag must not be null");
            throw new NullCheckException("Feature Flag must not be null ");
        }

        if(mapping.getFeatureLimitValue()==null){
            log.error("Feature Limit Value must not be null");
            throw new NullCheckException("Feature Limit Value must not be null ");
        }

        if(mapping.getPeriodType()==null){
            log.error("Period type must not be null");
            throw new NullCheckException("Period type must not be null ");
        }

        SubscriptionFeatureMapping dbSubscriptionFeatureMapping = subscriptionFeatureMappingRepository.findById(mapping.getId())
                .orElseThrow(()->new IdNotFoundException("Subscription Feature Id : "+mapping.getId()+" not found"));

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(mapping.getSubscriptionPlanId())
                .orElseThrow(()-> new IdNotFoundException("Subscription Not found for the id : "+mapping.getSubscriptionPlanId()));

        FeatureFlags dbFeature = featureFlagRepository.findByIdAndIsActiveTrue(mapping.getFeatureFlagId())
                .orElseThrow(()->new IdNotFoundException("Feature not found for the id : "+mapping.getFeatureFlagId()));

        Users dbUser = usersRepository.findByIdAndIsActiveTrue(mapping.getCreatedById())
                .orElseThrow(()-> new IdNotFoundException("User Id : "+mapping.getCreatedById()+" not found !"));

        dbSubscriptionFeatureMapping.setFeatureFlagId(dbFeature);
        dbSubscriptionFeatureMapping.setCreatedBy(dbUser);
        dbSubscriptionFeatureMapping.setUpdatedBy(dbUser);
        dbSubscriptionFeatureMapping.setSubscriptionPlanId(dbSubscriptionPlan);
        dbSubscriptionFeatureMapping.setUpdatedAt(LocalDateTime.now());
        dbSubscriptionFeatureMapping.setPeriodType(mapping.getPeriodType());
        dbSubscriptionFeatureMapping.setFeatureLimitValue(mapping.getFeatureLimitValue());
        dbSubscriptionFeatureMapping.setIsEnabled(true);
        dbSubscriptionFeatureMapping.setDisabledAt(null);

        log.info("Subscription Feature Updating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_FEATURE+CommonConstants.PLAN+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<BaseResponse<PageResponse<List<FeatureFlagDto>, FeatureFlagCountDTo>>> getFeatureFlagsBySubscriptionPlanId(Long id,int page , int size){
        log.info("Subscription Feature flags Get Method Started...");

        if(id==null){
            log.error("Subscription Id must not be null ");
            throw new NullCheckException("Subscription Feature Id must not be null");
        }
        Pageable pageable =PageRequest.of(page,size);

        Page<FeatureFlags> dbFeatureFlags = subscriptionFeatureMappingRepository.findBySubscriptionPlanId(id,pageable);

        if(dbFeatureFlags==null){
            log.info("No Records Found");
            throw new CustomException("No Records Found");
        }

        List<FeatureFlagDto> result = new ArrayList<>();
        for(FeatureFlags flags : dbFeatureFlags){
            FeatureFlagDto featureFlagDto = new FeatureFlagDto();
            featureFlagDto.setFeatureKey(flags.getFeatureKey());
            featureFlagDto.setFeatureName(flags.getFeatureName());
            featureFlagDto.setId(flags.getId());
            featureFlagDto.setFeatureDataType(flags.getFeatureDataType().name());
            featureFlagDto.setDescription(flags.getDescription());
            featureFlagDto.setCategory(flags.getCategory());
            featureFlagDto.setCreatedAt(flags.getCreatedAt());
            featureFlagDto.setCreatedById(flags.getCreatedBy().getId());
            featureFlagDto.setUpdatedAt(flags.getUpdatedAt());
            featureFlagDto.setUpdatedById(flags.getUpdatedBy().getId());
            featureFlagDto.setIsGlobalEnabled(flags.getIsGlobalEnabled());
            result.add(featureFlagDto);
        }
        log.info("Feature Count db call started");
        Object dbObject = subscriptionFeatureMappingRepository.getFeatureFlagCount(id);
        Object[] objectArray = (Object[]) dbObject;
        FeatureFlagCountDTo counts = new FeatureFlagCountDTo();
        counts.setTotalCount(((Number)objectArray[0]).longValue());
        counts.setActiveCount(((Number)objectArray[1]).longValue());
        counts.setInActiveCount(((Number)objectArray[2]).longValue());
        counts.setParticularCount(((Number)objectArray[3]).longValue());
        log.info("Page Response creation started");
        PageResponse<List<FeatureFlagDto>, FeatureFlagCountDTo> pageResponse = new PageResponse<>();
        pageResponse.setPage(dbFeatureFlags.getNumber());
        pageResponse.setTotalPages(dbFeatureFlags.getTotalPages());
        pageResponse.setHasNext(dbFeatureFlags.hasNext());
        pageResponse.setHasPrevious(dbFeatureFlags.hasPrevious());
        pageResponse.setData(result);
        pageResponse.setCounts(counts);
        pageResponse.setTotalElements(dbFeatureFlags.getTotalElements());

        BaseResponse<PageResponse<List<FeatureFlagDto>,FeatureFlagCountDTo>> baseResponse = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,pageResponse);

        return ResponseEntity.ok(baseResponse);

    }
    @Override
    public ResponseEntity<@NonNull BaseResponse<SubscriptionFeatureMappingDto>> getSubscriptionFeature(Long id) {

        log.info("Subscription Feature Get Method Started...");

        if(id==null){
            log.error("Subscription Feature Id must not be null ");
            throw new NullCheckException("Subscription Feature Id must not be null");
        }
        SubscriptionFeatureMapping dbSubscriptionFeatureMapping = subscriptionFeatureMappingRepository.findById(id)
                .orElseThrow(()->new IdNotFoundException("Subscription Feature Id : "+id+" not found"));

        SubscriptionFeatureMappingDto subscriptionFeatureMappingDto = new SubscriptionFeatureMappingDto();
        if(Boolean.TRUE == dbSubscriptionFeatureMapping.getIsEnabled()){
            subscriptionFeatureMappingDto.setFeatureFlagId(dbSubscriptionFeatureMapping.getFeatureFlagId().getId());
            subscriptionFeatureMappingDto.setCreatedById(dbSubscriptionFeatureMapping.getCreatedBy().getId());
            subscriptionFeatureMappingDto.setUpdatedById(dbSubscriptionFeatureMapping.getUpdatedBy().getId());
            subscriptionFeatureMappingDto.setSubscriptionPlanId(dbSubscriptionFeatureMapping.getSubscriptionPlanId().getId());
            subscriptionFeatureMappingDto.setCreatedAt(dbSubscriptionFeatureMapping.getCreatedAt());
            subscriptionFeatureMappingDto.setUpdatedAt(dbSubscriptionFeatureMapping.getUpdatedAt());
            subscriptionFeatureMappingDto.setPeriodType(dbSubscriptionFeatureMapping.getPeriodType());
            subscriptionFeatureMappingDto.setFeatureLimitValue(dbSubscriptionFeatureMapping.getFeatureLimitValue());
        }else{
            log.info("Subscription Feature Record not found");
            throw new NotFoundException("Subscription Feature Record not found");
        }

        log.info("Subscription Feature Get Method Ended...");
        BaseResponse<SubscriptionFeatureMappingDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,subscriptionFeatureMappingDto);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<SubscriptionFeatureMappingDto>>> getAllSubscriptionFeatures() {
        log.info("Subscription Feature Get All Method Started...");

        List<SubscriptionFeatureMappingDto> result = new ArrayList<>();
        List<SubscriptionFeatureMapping> dbList = subscriptionFeatureMappingRepository.findAll();
        if(!dbList.isEmpty()){
            for(SubscriptionFeatureMapping dbSubscriptionFeatureMapping : dbList){
                SubscriptionFeatureMappingDto subscriptionFeatureMappingDto = new SubscriptionFeatureMappingDto();
                if(Boolean.TRUE== dbSubscriptionFeatureMapping.getIsEnabled()){
                    subscriptionFeatureMappingDto.setFeatureFlagId(dbSubscriptionFeatureMapping.getFeatureFlagId().getId());
                    subscriptionFeatureMappingDto.setCreatedById(dbSubscriptionFeatureMapping.getCreatedBy().getId());
                    subscriptionFeatureMappingDto.setUpdatedById(dbSubscriptionFeatureMapping.getUpdatedBy().getId());
                    subscriptionFeatureMappingDto.setSubscriptionPlanId(dbSubscriptionFeatureMapping.getSubscriptionPlanId().getId());
                    subscriptionFeatureMappingDto.setCreatedAt(dbSubscriptionFeatureMapping.getCreatedAt());
                    subscriptionFeatureMappingDto.setUpdatedAt(dbSubscriptionFeatureMapping.getUpdatedAt());
                    subscriptionFeatureMappingDto.setPeriodType(dbSubscriptionFeatureMapping.getPeriodType());
                    subscriptionFeatureMappingDto.setFeatureLimitValue(dbSubscriptionFeatureMapping.getFeatureLimitValue());
                    result.add(subscriptionFeatureMappingDto);
                }
            }
        }
        log.info("Subscription Feature Get All Method Ended...");
        BaseResponse<List<SubscriptionFeatureMappingDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionFeature(Long id) {

        log.info("Subscription Feature Delete Method Started...");

        if(id==null){
            log.error("Subscription Feature Id must not be null");
            throw new NullCheckException("Subscription Feature Id must not be null");
        }
        SubscriptionFeatureMapping dbResult =  subscriptionFeatureMappingRepository.findById(id).orElseThrow(()->new IdNotFoundException("Subscription Feature Plan not found for the id : "+id));

        dbResult.setIsEnabled(false);
        subscriptionFeatureMappingRepository.save(dbResult);

        log.info("Subscription Feature Delete Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_FEATURE+CommonConstants.PLAN+CommonConstants.DELETED);
        return ResponseEntity.ok(response);
    }
}
