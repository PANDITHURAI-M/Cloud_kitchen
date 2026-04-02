package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.SubscriptionCountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPlanDto;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.repository.SubscriptionPlanRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionPlanService;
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
public class SubscriptionPlanServiceImpl implements SubscriptionPlanService {

    private static final Logger log = LoggerFactory.getLogger(SubscriptionPlanServiceImpl.class);

    private final SubscriptionPlanRepository subscriptionPlanRepository;

    private final UsersRepository usersRepository;

    public SubscriptionPlanServiceImpl(SubscriptionPlanRepository subscriptionPlanRepository, UsersRepository usersRepository) {
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<BaseResponse<String>> createSubscription(SubscriptionPlanDto subscriptionPlans) {

        log.info("Subscription Method Started ...");

        validateSubscriptionPlanDto(subscriptionPlans);

        SubscriptionPlans plan = new SubscriptionPlans();
        plan.setPlanName(subscriptionPlans.getPlanName());
        plan.setPlanCode(subscriptionPlans.getPlanCode());
        plan.setCurrency(subscriptionPlans.getCurrency());
        plan.setDescription(subscriptionPlans.getDescription());
        plan.setPricePerYear(subscriptionPlans.getPricePerYear());
        plan.setPricePerMonth(subscriptionPlans.getPricePerMonth());
        plan.setCreatedAt(LocalDateTime.now());
        plan.setUpdatedAt(LocalDateTime.now());
        plan.setIsActive(true);
        plan.setIsDeleted(false);
        Users dbUser = usersRepository.findByIdAndIsActiveTrue(subscriptionPlans.getCreatedById())
                .orElseThrow(() -> new IdNotFoundException("User id :  " + subscriptionPlans.getCreatedById() + " not found  "));
        plan.setUpdatedBy(dbUser);
        plan.setCreatedBy(dbUser);
        subscriptionPlanRepository.save(plan);

        log.info("Subscription Plan Created... ");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.SUBSCRIPTION + CommonConstants.PLAN + CommonConstants.CREATED);
        return ResponseEntity.ok(response);

    }


    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateSubscription(SubscriptionPlanDto subscriptionPlans) {

        log.info("Subscription Updating Method Started...");
        validateSubscriptionPlanDto(subscriptionPlans);

        SubscriptionPlans plan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionPlans.getId())
                .orElseThrow(() -> new IdNotFoundException("Subscription id : " + subscriptionPlans.getId() + " is  not found "));
        plan.setPlanName(subscriptionPlans.getPlanName());
        plan.setPlanCode(subscriptionPlans.getPlanCode());
        plan.setCurrency(subscriptionPlans.getCurrency());
        plan.setDescription(subscriptionPlans.getDescription());
        plan.setPricePerYear(subscriptionPlans.getPricePerYear());
        plan.setPricePerMonth(subscriptionPlans.getPricePerMonth());
        Users dbUser = usersRepository.findByIdAndIsActiveTrue(subscriptionPlans.getCreatedById())
                .orElseThrow(() -> new IdNotFoundException("UpdatedBy User id :  " + subscriptionPlans.getCreatedById() + " not found ! "));
        plan.setUpdatedBy(dbUser);
        plan.setCreatedBy(dbUser);
        plan.setUpdatedAt(LocalDateTime.now());
        subscriptionPlanRepository.save(plan);

        log.info("Subscription Created and Methods Ends...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.SUBSCRIPTION + CommonConstants.PLAN + CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<SubscriptionPlanDto>> getSubscription(Long subscriptionId) {

        log.info("Get Subscription Method Started...");

        if (subscriptionId == null) {
            log.info("Subscription Id must not be null");
            throw new NullCheckException("Subscription Id must not be null");
        }

        SubscriptionPlans subscriptionPlans = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionId).orElseThrow(() -> new IdNotFoundException("Subscription Id : " + subscriptionId + " not found . "));
        SubscriptionPlanDto subscriptionPlanDto = extractSubscriptionPlanDto(subscriptionPlans);

        log.info("Get Subscription Method Ended...");

        BaseResponse<SubscriptionPlanDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, subscriptionPlanDto);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<SubscriptionPlanDto>,SubscriptionCountDto>>> getAllSubscription(int page, int size) {

        log.info("Get All Subscription Method Started...");

         Pageable pageable= PageRequest.of(page,size);
        List<SubscriptionPlanDto> result = new ArrayList<>();
        Page<SubscriptionPlans> dbList = subscriptionPlanRepository.findAll(pageable);
        if (!dbList.isEmpty()) {
            for (SubscriptionPlans subscriptionPlans : dbList) {
                result.add(extractSubscriptionPlanDto(subscriptionPlans));
            }
        }
        PageResponse<List<SubscriptionPlanDto>,SubscriptionCountDto> pageResponse = new PageResponse<>();
        pageResponse.setPage(dbList.getNumber()+1);
        pageResponse.setTotalPages(dbList.getTotalPages());
        pageResponse.setHasPrevious(dbList.hasPrevious());
        pageResponse.setHasNext(dbList.hasNext());
        pageResponse.setData(result);

        Object dbCount = subscriptionPlanRepository.findSubscriptionCounts();
        Object[] objectArray = (Object[]) dbCount;
        SubscriptionCountDto subscriptionCountDto = new SubscriptionCountDto();
        subscriptionCountDto.setTotalCount(((Number)objectArray[0]).longValue());
        subscriptionCountDto.setActiveCount(((Number)objectArray[1]).longValue());
        subscriptionCountDto.setSubscribersCount(((Number)objectArray[2]).longValue());
        subscriptionCountDto.setTotalRevenue(((Number)objectArray[3]).doubleValue());
        pageResponse.setCounts(subscriptionCountDto);
        log.info("Get All Subscription Method Ended...");

        BaseResponse<PageResponse<List<SubscriptionPlanDto>,SubscriptionCountDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, pageResponse);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscription(Long subscriptionId) {

        log.info("Delete Subscription Method Started...");

        if (subscriptionId == null) {
            log.info("Subscription Id must not be null ");
            throw new NullCheckException("Subscription Id must not be null");
        }

        SubscriptionPlans plan = subscriptionPlanRepository.findByIdAndIsDeletedFalse(subscriptionId)
                .orElseThrow(() -> new IdNotFoundException("Subscription id : " + subscriptionId + " not found... "));
        plan.setIsDeleted(true);
        subscriptionPlanRepository.save(plan);

        log.info("Delete Subscription Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS, CommonConstants.SUBSCRIPTION + CommonConstants.PLAN + CommonConstants.ID + subscriptionId + CommonConstants.DELETED);
        return ResponseEntity.ok(response);
    }

    public SubscriptionPlanDto extractSubscriptionPlanDto(SubscriptionPlans subscriptionPlans) {
        SubscriptionPlanDto subscriptionPlanDto = new SubscriptionPlanDto();
        if (Boolean.TRUE == subscriptionPlans.getIsActive()) {

            subscriptionPlanDto.setPlanName(subscriptionPlans.getPlanName());
            subscriptionPlanDto.setPlanCode(subscriptionPlans.getPlanCode());
            subscriptionPlanDto.setCurrency(subscriptionPlans.getCurrency());
            subscriptionPlanDto.setDescription(subscriptionPlans.getDescription());
            subscriptionPlanDto.setPricePerYear(subscriptionPlans.getPricePerYear());
            subscriptionPlanDto.setPricePerMonth(subscriptionPlans.getPricePerMonth());
            subscriptionPlanDto.setCreatedAt(LocalDateTime.now());
            subscriptionPlanDto.setUpdatedAt(LocalDateTime.now());
            Users dbUser = usersRepository.findById(subscriptionPlans.getCreatedBy().getId())
                    .orElseThrow(() -> new IdNotFoundException("User id : " + subscriptionPlans.getCreatedBy().getId() + " not found."));
            subscriptionPlanDto.setUpdatedById(dbUser.getId());
            subscriptionPlanDto.setCreatedById(dbUser.getId());
        }
        return subscriptionPlanDto;
    }

    private void validateSubscriptionPlanDto(SubscriptionPlanDto subscriptionPlans) {

        if (subscriptionPlans == null) {
            log.info("Subscription Plan Details missing");
            throw new NullCheckException("Subscription Must not be null");
        }

        if (subscriptionPlans.getPlanName() == null) {
            log.info("Subscription Plan must not be null");
            throw new NullCheckException("Subscription Plan must not be null");
        }

        if (subscriptionPlans.getPlanCode() == null) {
            log.info("Subscription Code must not be null");
            throw new NullCheckException("Subscription Code must not be null");
        }

        if (subscriptionPlans.getPricePerMonth() < 0.0) {
            log.info("Price Per Month must not be less than 0.0 ");
            throw new CustomException("Price Per Month must not be less than 0.0");
        }
    }
}
