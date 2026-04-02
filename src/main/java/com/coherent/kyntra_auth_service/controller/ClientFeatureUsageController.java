package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.ClientFeatureUsageDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.ClientFeatureUsageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ClientFeatureUsageController {

    private final ClientFeatureUsageService clientFeatureUsageService;

    public ClientFeatureUsageController(ClientFeatureUsageService clientFeatureUsageService) {
        this.clientFeatureUsageService = clientFeatureUsageService;
    }

    @PostMapping("/clientusage")
    public ResponseEntity<BaseResponse<String>> createClientUsage(@RequestBody ClientFeatureUsageDto clientFeatureUsageDto){
        return clientFeatureUsageService.createClientUsage(clientFeatureUsageDto);

    }

    @PutMapping("/clientusage")
    public ResponseEntity<BaseResponse<String>> updateClientUsage(@RequestBody ClientFeatureUsageDto clientFeatureUsageDto){
        return clientFeatureUsageService.updateClientUsage(clientFeatureUsageDto);

    }

    @GetMapping("/clientusage")
    public ResponseEntity<BaseResponse<List<ClientFeatureUsageDto>>> getAllClientUsage(){
        return clientFeatureUsageService.getAll();
    }

    @GetMapping("/clientusage/{id}")
    public ResponseEntity<BaseResponse<ClientFeatureUsageDto>> getClientUsage(@PathVariable("id")Long id){
        return clientFeatureUsageService.getClientUsage(id);

    }

    @DeleteMapping("/clientusage/{id}")
    public ResponseEntity<BaseResponse<String>> deleteClientUsage(@PathVariable("id")Long id){
        return clientFeatureUsageService.deleteClientUsage(id);

    }
}
