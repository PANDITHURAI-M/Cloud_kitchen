package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.SubscriptionModuleMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.serviceimpl.SubscriptionModuleMappingServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubscriptionModuleMappingController {

    private final SubscriptionModuleMappingServiceImpl subscriptionModuleMappingService;

    public SubscriptionModuleMappingController(SubscriptionModuleMappingServiceImpl subscriptionModuleMappingService) {
        this.subscriptionModuleMappingService = subscriptionModuleMappingService;
    }

    @PostMapping("/subscriptionModule")
    public ResponseEntity<BaseResponse<String>> createSubscriptionModule(@RequestBody SubscriptionModuleMappingDto subscriptionModuleMappingDto){
        return subscriptionModuleMappingService.createSubscriptionModule(subscriptionModuleMappingDto);
    }

    @PutMapping("/subscriptionModule")
    public ResponseEntity<BaseResponse<String>> updateSubscriptionModule(@RequestBody SubscriptionModuleMappingDto subscriptionModuleMappingDto){
        return subscriptionModuleMappingService.updateSubscriptionModule(subscriptionModuleMappingDto);

    }

    @GetMapping("/subscriptionModule/{id}")
    public ResponseEntity<BaseResponse<SubscriptionModuleMappingDto>> getSubscriptionModule(@PathVariable("id") Long id){
        return subscriptionModuleMappingService.getSubscriptionModule(id);
    }

    @GetMapping("/subscriptionModule")
    public ResponseEntity<BaseResponse<List<SubscriptionModuleMappingDto>>> getAllSubscriptionModule(){
        return subscriptionModuleMappingService.getAllSubscriptionModule();
    }

    @DeleteMapping("/subscriptionModule/{id}")
    public ResponseEntity<BaseResponse<String>> deleteSubscriptionModule(@PathVariable("id") Long id){
        return subscriptionModuleMappingService.deleteSubscriptionModule(id);
    }


}
