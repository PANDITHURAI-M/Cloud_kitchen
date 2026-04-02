package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPermissionMappingDto;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.model.*;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionPermissionMappingService;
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
public class SubscriptionPermissionMappingServiceImpl implements SubscriptionPermissionMappingService {

    private final Logger log = LoggerFactory.getLogger(SubscriptionPermissionMappingServiceImpl.class);

    private final SubscriptionPermissionMappingRepository subscriptionPermissionMappingRepository;
    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final PermissionsRepository permissionsRepository;
    private final SubscriptionModuleMappingRepository subscriptionModulesRepository;
    private final UsersRepository usersRepository;

    public SubscriptionPermissionMappingServiceImpl(SubscriptionPermissionMappingRepository subscriptionPermissionMappingRepository, SubscriptionPlanRepository subscriptionPlanRepository, PermissionsRepository permissionsRepository, SubscriptionModuleMappingRepository modulesRepository, UsersRepository usersRepository) {
        this.subscriptionPermissionMappingRepository = subscriptionPermissionMappingRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.permissionsRepository = permissionsRepository;
        this.subscriptionModulesRepository = modulesRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<BaseResponse<String>> createSubscriptionPermission(SubscriptionPermissionMappingDto subscriptionPermissionMappingDto) {

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.CREATE_METHOD_STARTED);

        validateDto(subscriptionPermissionMappingDto);

        SubscriptionModuleMapping dbSubscriptionModuleMapping = subscriptionModulesRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getModuleMappingId())
                .orElseThrow(()->{
                    log.info("Subscription Module Id not found");
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.NOT_FOUND);
                });

        Permissions dbPermissions = permissionsRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getPermissionId())
                .orElseThrow(()->{
                    log.info("Permission Id ={} not found",subscriptionPermissionMappingDto.getPermissionId());
                    return new NotFoundException(CommonConstants.PERMISSIONS_ID+subscriptionPermissionMappingDto.getPermissionId()+CommonConstants.NOT_FOUND);
                });

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getSubscriptionPlanId())
                .orElseThrow(()->{
                    log.info("Subscription Id Not found ");
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                });

        Users dbCreatedUser = usersRepository.findByIdAndIsActiveTrue(subscriptionPermissionMappingDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("Created by User Id ={} not found ",subscriptionPermissionMappingDto.getCreatedBy());
                    return new NotFoundException(CommonConstants.USER_ID+subscriptionPermissionMappingDto.getCreatedBy()+CommonConstants.NOT_FOUND);
                });

        SubscriptionPermissionMapping mapping = new SubscriptionPermissionMapping();

        mapping.setModuleMappingId(dbSubscriptionModuleMapping);
        mapping.setSubscriptionPlanId(dbSubscriptionPlan);
        mapping.setCreatedAt(LocalDateTime.now());
        mapping.setUpdatedAt(LocalDateTime.now());
        mapping.setIsDeleted(false);
        mapping.setIsEnabled(true);
        mapping.setPermissionId(dbPermissions);
        mapping.setCreatedBy(dbCreatedUser.getId());
        mapping.setUpdatedBy(dbCreatedUser.getId());

        subscriptionPermissionMappingRepository.save(mapping);
        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.CREATE_METHOD_ENDED);
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionPermission(SubscriptionPermissionMappingDto subscriptionPermissionMappingDto) {

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.UPDATE_METHOD_STARTED);

        validateDto(subscriptionPermissionMappingDto);

        SubscriptionPermissionMapping mapping = subscriptionPermissionMappingRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getId())
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+CommonConstants.NOT_FOUND);
                });

        SubscriptionModuleMapping dbSubscriptionModuleMapping = subscriptionModulesRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getModuleMappingId())
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.NOT_FOUND);
                });

        Permissions dbPermissions = permissionsRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getPermissionId())
                .orElseThrow(()->{
                    log.info("Permission Id = {} not found ",subscriptionPermissionMappingDto.getPermissionId());
                    return new NotFoundException(CommonConstants.PERMISSIONS_ID+subscriptionPermissionMappingDto.getPermissionId()+CommonConstants.NOT_FOUND);
                });

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionPermissionMappingDto.getSubscriptionPlanId())
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                });

        Users dbCreatedUser = usersRepository.findByIdAndIsActiveTrue(subscriptionPermissionMappingDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("Created User ID not found ");
                    return new NotFoundException(CommonConstants.USER_ID+subscriptionPermissionMappingDto.getCreatedBy()+CommonConstants.NOT_FOUND);
                });


        mapping.setModuleMappingId(dbSubscriptionModuleMapping);
        mapping.setSubscriptionPlanId(dbSubscriptionPlan);
        mapping.setUpdatedAt(LocalDateTime.now());
        mapping.setPermissionId(dbPermissions);
        mapping.setCreatedBy(dbCreatedUser.getId());
        mapping.setUpdatedBy(dbCreatedUser.getId());

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.UPDATE_METHOD_ENDED);
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<SubscriptionPermissionMappingDto>> getSubscriptionPermission(Long id) {

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.GET_METHOD_STARTED);

        if(id==null){
            log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+CommonConstants.MUST_NOT_BE_NULL);
        }

        SubscriptionPermissionMapping dbSubscriptionPermissionMapping = subscriptionPermissionMappingRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info("Subscription Permission Id Not found ");
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+id+CommonConstants.NOT_FOUND);
                });

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.GET_METHOD_ENDED);
        BaseResponse<SubscriptionPermissionMappingDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,extractPermissionMappingDto(dbSubscriptionPermissionMapping));
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<SubscriptionPermissionMappingDto>, CountDto>>> getAllSubscriptionPermission(int page, int size) {
        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.GET_ALL_METHOD_STARTED);

        Pageable pageable = PageRequest.of(page,size);
        Page<SubscriptionPermissionMapping> dbList = subscriptionPermissionMappingRepository.findAllAndIsDeletedFalse(pageable);
        List<SubscriptionPermissionMappingDto> resultList = new ArrayList<>();

        if(!dbList.isEmpty()){
            for(SubscriptionPermissionMapping mapping : dbList.getContent()){
                resultList.add(extractPermissionMappingDto(mapping));
            }
        }else{
            throw new NotFoundException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.NO_RECORDS);
        }
        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.GET_ALL_METHOD_ENDED);

        PageResponse<List<SubscriptionPermissionMappingDto>,CountDto> pageResponse = new PageResponse<>();
        pageResponse.setPage(dbList.getNumber());
        pageResponse.setTotalPages(dbList.getTotalPages());
        pageResponse.setHasNext(dbList.hasNext());
        pageResponse.setHasPrevious(dbList.hasPrevious());
        pageResponse.setData(resultList);
        pageResponse.setTotalElements(dbList.getTotalElements());
        BaseResponse<PageResponse<List<SubscriptionPermissionMappingDto>,CountDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,pageResponse);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionPermission(Long id) {
        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.DELETE_METHOD_STARTED);

        if(id==null){
            log.info("Subscription Permission Id must not be null ");
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+CommonConstants.MUST_NOT_BE_NULL);
        }

        SubscriptionPermissionMapping dbSubscriptionPermissionMapping = subscriptionPermissionMappingRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info("Subscription Permission Id ={} not found ",id);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.ID+id+CommonConstants.NOT_FOUND);
                });
        dbSubscriptionPermissionMapping.setIsEnabled(false);
        dbSubscriptionPermissionMapping.setIsDeleted(true);

        subscriptionPermissionMappingRepository.save(dbSubscriptionPermissionMapping);

        log.info(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.DELETE_METHOD_ENDED);

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.PLAN+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    private static SubscriptionPermissionMappingDto extractPermissionMappingDto(SubscriptionPermissionMapping subscriptionPermissionMapping){

        if(subscriptionPermissionMapping==null){
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_PERMISSION+CommonConstants.NOT_FOUND);
        }
            SubscriptionPermissionMappingDto result = new SubscriptionPermissionMappingDto();
            result.setId(subscriptionPermissionMapping.getId());
            result.setSubscriptionPlanId(subscriptionPermissionMapping.getSubscriptionPlanId().getId());
            result.setPermissionId(subscriptionPermissionMapping.getPermissionId().getId());
            result.setModuleMappingId(subscriptionPermissionMapping.getModuleMappingId().getId());
            result.setCreatedAt(subscriptionPermissionMapping.getCreatedAt());
            result.setUpdatedAt(subscriptionPermissionMapping.getUpdatedAt());
            result.setCreatedBy(subscriptionPermissionMapping.getCreatedBy());
            result.setUpdatedBy(subscriptionPermissionMapping.getUpdatedBy());

        return  result;
    }

    private void validateDto(SubscriptionPermissionMappingDto dto) {
        if (dto == null)
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_PERMISSION + CommonConstants.MUST_NOT_BE_NULL);

        if (dto.getPermissionId() == null)
            throw new NullCheckException(CommonConstants.PERMISSIONS_ID + CommonConstants.MUST_NOT_BE_NULL);

        if (dto.getSubscriptionPlanId() == null)
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_ID + CommonConstants.MUST_NOT_BE_NULL);

        if (dto.getModuleMappingId() == null)
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_MODULE + CommonConstants.MUST_NOT_BE_NULL);
    }

}
