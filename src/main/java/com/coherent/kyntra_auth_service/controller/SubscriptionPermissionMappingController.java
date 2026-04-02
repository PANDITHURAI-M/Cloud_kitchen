package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SubscriptionPermissionMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.serviceimpl.SubscriptionPermissionMappingServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubscriptionPermissionMappingController {


       private final SubscriptionPermissionMappingServiceImpl subscriptionPermissionMappingService;

    public SubscriptionPermissionMappingController(SubscriptionPermissionMappingServiceImpl subscriptionPermissionMappingService) {
        this.subscriptionPermissionMappingService = subscriptionPermissionMappingService;
    }


    @PostMapping("/subscriptionPermission")
        public ResponseEntity<BaseResponse<String>> createSubscriptionModule(@RequestBody SubscriptionPermissionMappingDto subscriptionPermissionMappingDto){
            return subscriptionPermissionMappingService.createSubscriptionPermission(subscriptionPermissionMappingDto);

        }

        @PutMapping("/subscriptionPermission")
        public ResponseEntity<BaseResponse<String>> updateSubscriptionModule(@RequestBody SubscriptionPermissionMappingDto subscriptionPermissionMappingDto){
            return subscriptionPermissionMappingService.updateSubscriptionPermission(subscriptionPermissionMappingDto);

        }

        @GetMapping("/subscriptionPermission/{id}")
        public ResponseEntity<BaseResponse<SubscriptionPermissionMappingDto>> getSubscriptionModule(@PathVariable("id") Long id) {
            return subscriptionPermissionMappingService.getSubscriptionPermission(id);
        }

        @GetMapping("/subscriptionPermission")
        public ResponseEntity<BaseResponse<PageResponse<List<SubscriptionPermissionMappingDto>, CountDto>>> getAllSubscriptionModule(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                                                                     @RequestParam(value="size",defaultValue = "5")int size){
            return subscriptionPermissionMappingService.getAllSubscriptionPermission(page,size);
        }

        @DeleteMapping("/subscriptionPermission/{id}")
        public ResponseEntity<BaseResponse<String>> deleteSubscriptionModule(@PathVariable("id") Long id){
            return subscriptionPermissionMappingService.deleteSubscriptionPermission(id);

        }


}
