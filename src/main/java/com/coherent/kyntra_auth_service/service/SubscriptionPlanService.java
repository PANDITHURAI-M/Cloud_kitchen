package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.SubscriptionCountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPlanDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SubscriptionPlanService {

    ResponseEntity<@NonNull BaseResponse<String>> createSubscription(SubscriptionPlanDto subscriptionPlans);

    ResponseEntity<@NonNull BaseResponse<String>> updateSubscription(SubscriptionPlanDto subscriptionPlans);

    ResponseEntity<@NonNull BaseResponse<SubscriptionPlanDto>>  getSubscription(Long subscriptionId);

    ResponseEntity<@NonNull BaseResponse<PageResponse<List<SubscriptionPlanDto>, SubscriptionCountDto>>>  getAllSubscription(int page, int size);

    ResponseEntity<@NonNull BaseResponse<String>> deleteSubscription(Long subscriptionId);
}
