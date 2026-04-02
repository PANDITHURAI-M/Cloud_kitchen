package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.ClientSubscriptionPlanMappingDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.ClientSubscriptionMappingService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ClientSubscriptionPlanController {

    private final ClientSubscriptionMappingService clientSubscriptionMappingService;

    public ClientSubscriptionPlanController(ClientSubscriptionMappingService clientSubscriptionMappingService) {
        this.clientSubscriptionMappingService = clientSubscriptionMappingService;
    }

    @PostMapping("/clientsplan")
    public ResponseEntity<@NonNull BaseResponse<String>> createClientPlan(@RequestBody ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto){

        return clientSubscriptionMappingService.createClientSubscription(clientSubscriptionPlanMappingDto);


    }

    @PutMapping("/clientsplan")
    public ResponseEntity<@NonNull  BaseResponse<String>> updateClientPlan(@RequestBody ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto){

        return clientSubscriptionMappingService.updateClientSubscription(clientSubscriptionPlanMappingDto);

    }

    @GetMapping("/clientsplan/{id}")
    public ResponseEntity<@NonNull  BaseResponse<ClientSubscriptionPlanMappingDto>> getClientPlan(@PathVariable("id")Long id){

        return clientSubscriptionMappingService.getClientSubscription(id);


    }

    @DeleteMapping("/clientsplan/{id}")
    public ResponseEntity<@NonNull  BaseResponse<String>> deleteClientPlan(@PathVariable("id")Long id){

        return clientSubscriptionMappingService.deleteClientSubscription(id);

    }

}
