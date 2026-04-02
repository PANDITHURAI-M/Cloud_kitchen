package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.FeatureFlagCountDTo;
import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionFeatureMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SubscriptionFeaturePlanMappingService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubscriptionFeaturePlanMappingController {

    private final SubscriptionFeaturePlanMappingService  subscriptionFeaturePlanMappingService;

    public SubscriptionFeaturePlanMappingController(SubscriptionFeaturePlanMappingService subscriptionFeaturePlanMappingService) {
        this.subscriptionFeaturePlanMappingService = subscriptionFeaturePlanMappingService;
    }


    @PostMapping("/subscriptionfeature")
    public ResponseEntity<@NonNull BaseResponse<String>> createSubscriptionFeatureMapping(@RequestBody SubscriptionFeatureMappingDto subscriptionFeatureMappingDto){
        return subscriptionFeaturePlanMappingService.createSubscriptionFeature(subscriptionFeatureMappingDto);

    }

    @PutMapping("/subscriptionfeature")
    public ResponseEntity<@NonNull BaseResponse<String>> updateSubscriptionFeatureMapping(@RequestBody SubscriptionFeatureMappingDto subscriptionFeatureMappingDto){
        return subscriptionFeaturePlanMappingService.updateSubscriptionFeature(subscriptionFeatureMappingDto);
    }

    @GetMapping("/subscriptionfeature/{id}")
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<FeatureFlagDto>, FeatureFlagCountDTo>>> getSubscriptionFeatureMapping(@PathVariable("id")Long id,
                                                                                                                                        @RequestParam(value = "page",defaultValue = "0")int page,
                                                                                                                                        @RequestParam(value = "size",defaultValue = "5")int size){
        return subscriptionFeaturePlanMappingService.getFeatureFlagsBySubscriptionPlanId(id,page,size);

    }

    @GetMapping("/subscriptionfeature")
    public ResponseEntity<@NonNull BaseResponse<List<SubscriptionFeatureMappingDto>>> getAllSubscriptionFeatureMapping(){
        return subscriptionFeaturePlanMappingService.getAllSubscriptionFeatures();

    }

    @DeleteMapping("/subscriptionfeature/{id}")
    public ResponseEntity<@NonNull BaseResponse<String>> deleteSubscriptionFeatureMapping(@PathVariable("id")Long id){
        return subscriptionFeaturePlanMappingService.deleteSubscriptionFeature(id);
    }

}
