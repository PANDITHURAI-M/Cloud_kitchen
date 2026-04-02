package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.SubscriptionModuleMappingDto;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.model.Modules;
import com.coherent.kyntra_auth_service.model.SubscriptionModuleMapping;
import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.ModulesRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionModuleMappingRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionPlanRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionModuleMappingService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class SubscriptionModuleMappingServiceImpl implements SubscriptionModuleMappingService {

    private final Logger log = LoggerFactory.getLogger(SubscriptionModuleMappingServiceImpl.class);

    private final SubscriptionModuleMappingRepository subscriptionModuleMappingRepository;

    private final SubscriptionPlanRepository subscriptionPlanRepository;

    private final ModulesRepository modulesRepository;

    private final UsersRepository usersRepository;
    public SubscriptionModuleMappingServiceImpl(SubscriptionModuleMappingRepository subscriptionModuleMappingRepository, SubscriptionPlanRepository subscriptionPlanRepository, ModulesRepository modulesRepository, UsersRepository usersRepository) {
        this.subscriptionModuleMappingRepository = subscriptionModuleMappingRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.modulesRepository = modulesRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionModule(SubscriptionModuleMappingDto subscriptionModuleMappingDto) {
        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.CREATE_METHOD_STARTED);

        validateDto(subscriptionModuleMappingDto);

        Modules dbModules = modulesRepository.findByIdAndIsActiveTrue(subscriptionModuleMappingDto.getModuleId())
                .orElseThrow(()->{
                    log.info(CommonConstants.MODULE_ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.MODULE_ID+CommonConstants.NOT_FOUND);
                });

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionModuleMappingDto.getModuleId())
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                });

        Users dbCreatedUser = usersRepository.findByIdAndIsActiveTrue(subscriptionModuleMappingDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info(CommonConstants.USER_ID+CommonConstants.PARENTHESIS+CommonConstants.NOT_FOUND,subscriptionModuleMappingDto.getCreatedBy());
                    return new NotFoundException(CommonConstants.USER_ID+subscriptionModuleMappingDto.getCreatedBy()+CommonConstants.NOT_FOUND);
                });

        SubscriptionModuleMapping subscriptionModuleMapping = new SubscriptionModuleMapping();

        subscriptionModuleMapping.setModuleId(dbModules);
        subscriptionModuleMapping.setSubscriptionPlanId(dbSubscriptionPlan);
        subscriptionModuleMapping.setCreatedAt(LocalDateTime.now());
        subscriptionModuleMapping.setUpdatedAt(LocalDateTime.now());
        subscriptionModuleMapping.setCreatedBy(dbCreatedUser.getId());
        subscriptionModuleMapping.setUpdatedBy(dbCreatedUser.getId());
        subscriptionModuleMapping.setIsDeleted(false);
        subscriptionModuleMappingRepository.save(subscriptionModuleMapping);

        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.CREATE_METHOD_ENDED);
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionModule(SubscriptionModuleMappingDto subscriptionModuleMappingDto) {

        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.UPDATE_METHOD_STARTED);

        validateDto(subscriptionModuleMappingDto);

        SubscriptionModuleMapping subscriptionModuleMapping = subscriptionModuleMappingRepository.findByIdAndIsDeletedFalse(subscriptionModuleMappingDto.getId())
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.NOT_FOUND);
                });

        Modules dbModules = modulesRepository.findByIdAndIsActiveTrue(subscriptionModuleMappingDto.getModuleId())
                .orElseThrow(()->{
                    log.info("Module Id not found");
                    return new NotFoundException(CommonConstants.MODULE_ID+CommonConstants.NOT_FOUND);
                });

        SubscriptionPlans dbSubscriptionPlan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionModuleMappingDto.getModuleId())
                .orElseThrow(()->{
                    log.info("Subscription Id not found ");
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_ID+CommonConstants.NOT_FOUND);
                });

        Users dbCreatedUser = usersRepository.findByIdAndIsActiveTrue(subscriptionModuleMappingDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("Created By User Id ={} not found",subscriptionModuleMappingDto.getCreatedBy());
                    return new NotFoundException(CommonConstants.USER_ID+subscriptionModuleMappingDto.getCreatedBy()+CommonConstants.NOT_FOUND);
                });


        subscriptionModuleMapping.setModuleId(dbModules);
        subscriptionModuleMapping.setSubscriptionPlanId(dbSubscriptionPlan);
        subscriptionModuleMapping.setUpdatedAt(LocalDateTime.now());
        subscriptionModuleMapping.setCreatedBy(dbCreatedUser.getId());
        subscriptionModuleMapping.setUpdatedBy(dbCreatedUser.getId());

        subscriptionModuleMappingRepository.save(subscriptionModuleMapping);
        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.UPDATE_METHOD_ENDED);

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<SubscriptionModuleMappingDto>> getSubscriptionModule(Long id) {

        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.GET_METHOD_STARTED);

        if(id==null){
            log.info(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
        }

        SubscriptionModuleMapping dbSubscriptionModuleMapping = subscriptionModuleMappingRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.NOT_FOUND);
                });

        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.GET_METHOD_ENDED);

        BaseResponse<SubscriptionModuleMappingDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS, extractSubscriptionModule(dbSubscriptionModuleMapping));
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<SubscriptionModuleMappingDto>>> getAllSubscriptionModule() {
        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.GET_ALL_METHOD_STARTED);

        List<SubscriptionModuleMapping> dbList = subscriptionModuleMappingRepository.findAll();
        List<SubscriptionModuleMappingDto> result = new ArrayList<>();
        if(!dbList.isEmpty()){
            for(SubscriptionModuleMapping mapping : dbList){
                result.add(extractSubscriptionModule(mapping));
            }
        }else{
            log.info(CommonConstants.NO_RECORDS);
            throw new NotFoundException(CommonConstants.NO_RECORDS);
        }

        log.info(CommonConstants.GET_ALL_METHOD_ENDED);
        BaseResponse<List<SubscriptionModuleMappingDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionModule(Long id) {
        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.DELETE_METHOD_STARTED);

        if(id==null){
            log.info(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
        }

        SubscriptionModuleMapping dbSubscriptionModuleMapping = subscriptionModuleMappingRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info(CommonConstants.SUBSCRIPTION_MODULE_ID+CommonConstants.PARENTHESIS+CommonConstants.NOT_FOUND,id);
                    return new NotFoundException(CommonConstants.SUBSCRIPTION_MODULE_ID+id+CommonConstants.NOT_FOUND);
                });

        dbSubscriptionModuleMapping.setIsDeleted(true);
        subscriptionModuleMappingRepository.save(dbSubscriptionModuleMapping);

        log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.DELETE_METHOD_ENDED);
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.SUBSCRIPTION_MODULE_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    public SubscriptionModuleMappingDto extractSubscriptionModule(SubscriptionModuleMapping subscriptionModuleMapping){
        SubscriptionModuleMappingDto result = new SubscriptionModuleMappingDto();

        result.setId(subscriptionModuleMapping.getId());
        result.setSubscriptionPlanId(subscriptionModuleMapping.getSubscriptionPlanId().getId());
        result.setModuleId(subscriptionModuleMapping.getModuleId().getId());
        result.setCreatedBy(subscriptionModuleMapping.getCreatedBy());
        result.setUpdatedBy(subscriptionModuleMapping.getUpdatedBy());
        result.setCreatedAt(subscriptionModuleMapping.getCreatedAt());
        result.setUpdatedAt(subscriptionModuleMapping.getUpdatedAt());
        return result;
    }

    private void validateDto(SubscriptionModuleMappingDto subscriptionModuleMappingDto){
        if(subscriptionModuleMappingDto==null){
            log.info(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_MODULE+CommonConstants.MUST_NOT_BE_NULL);
        }

        if(subscriptionModuleMappingDto.getModuleId()==null){
            log.info(CommonConstants.MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.MODULE_ID+CommonConstants.MUST_NOT_BE_NULL);
        }
        if(subscriptionModuleMappingDto.getSubscriptionPlanId()==null){
            log.info(CommonConstants.SUBSCRIPTION_ID+CommonConstants.MUST_NOT_BE_NULL);
            throw new NullCheckException(CommonConstants.SUBSCRIPTION_ID+CommonConstants.MUST_NOT_BE_NULL);
        }
    }
}
