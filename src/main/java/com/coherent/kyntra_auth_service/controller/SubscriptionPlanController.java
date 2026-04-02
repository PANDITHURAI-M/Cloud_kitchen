package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.SubscriptionCountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPlanDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionPlanService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionPlanService;

    public SubscriptionPlanController(SubscriptionPlanService subscriptionPlanService) {
        this.subscriptionPlanService = subscriptionPlanService;
    }

    @PostMapping("/ ")
    public ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionPlan(@RequestBody SubscriptionPlanDto subscriptionPlans){

        return subscriptionPlanService.createSubscription(subscriptionPlans);
    }

    @PutMapping("/subscriptions")
    public ResponseEntity<@NonNull  BaseResponse<String>> updateSubscriptionPlan(@RequestBody SubscriptionPlanDto subscriptionPlans){

        return subscriptionPlanService.updateSubscription(subscriptionPlans);
    }

    @GetMapping("/subscriptions/{id}")
    public ResponseEntity<@NonNull BaseResponse<SubscriptionPlanDto>> getSubscriptionPlan(@PathVariable("id")Long id){
        return subscriptionPlanService.getSubscription(id);

    }

    @GetMapping("/subscriptions")
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<SubscriptionPlanDto>, SubscriptionCountDto>>> getAllSubscriptionPlan(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                                                                       @RequestParam(value = "size",defaultValue = "5")int size){
        return subscriptionPlanService.getAllSubscription(page,size);
    }

    @DeleteMapping("/subscriptions/{id}")
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionPlan(@PathVariable("id")Long id){
        return   subscriptionPlanService.deleteSubscription(id);

    }
}
