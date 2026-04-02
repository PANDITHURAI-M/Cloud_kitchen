package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SeparateCreateTenantSetupDto;
import com.coherent.kyntra_auth_service.dto.SeparateTenantSetupUpdateDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SeparateTenantSetupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis")
public class TenantSetupController {

    private final SeparateTenantSetupService separateTenantSetupService;

    public TenantSetupController(SeparateTenantSetupService separateTenantSetupService) {
        this.separateTenantSetupService = separateTenantSetupService;
    }

    @PostMapping("/tenant_setup")
    public ResponseEntity<CommonResponse> createTenantSetup(@RequestBody SeparateCreateTenantSetupDto separateCreateTenantSetupDto){
        return separateTenantSetupService.createTenantSetup(separateCreateTenantSetupDto);
    }

    @PutMapping("/tenant_setup")
    public ResponseEntity<CommonResponse> updateTenantSetup(@RequestBody SeparateTenantSetupUpdateDto separateTenantSetupUpdateDto){
        return separateTenantSetupService.updateTenantSetup(separateTenantSetupUpdateDto);
    }

    @GetMapping("/tenant_setup")
    public BaseResponse<PageResponse<List<SeparateCreateTenantSetupDto>, CountDto>> getAll(@RequestParam(value ="page",defaultValue = "0") int page, @RequestParam(value = "size",defaultValue = "5") int size){
        return separateTenantSetupService.getall(page,size);

    }

    @DeleteMapping("/tenant_setup/{id}")
    public ResponseEntity<CommonResponse> deleteTenantSetup(@PathVariable long id){
        return separateTenantSetupService.deleteTenantSetup(id);
    }


}
