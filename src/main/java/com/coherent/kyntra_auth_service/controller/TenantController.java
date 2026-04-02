package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetTenantDto;
import com.coherent.kyntra_auth_service.dto.TenantsDto;
import com.coherent.kyntra_auth_service.dto.UpdateTenantDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.TenantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TenantController {

    private final TenantService tenantService;


    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping("/tenants")
    public ResponseEntity<CommonResponse> createTenant(@RequestBody TenantsDto tenantsDto){
        return  tenantService.createTenant(tenantsDto);
    }

    @PutMapping("/tenants")
    public ResponseEntity<CommonResponse> updateTenant(@RequestBody UpdateTenantDto updateTenantDto){

        return tenantService.updateTenant(updateTenantDto);
    }

    @GetMapping("/tenants/{id}")
    public BaseResponse<GetTenantDto>   getTenants(@PathVariable("id") Long id){

        return tenantService.getTenants(id);
    }

    @GetMapping("/tenants")
    public BaseResponse<PageResponse<List<GetTenantDto>, CountDto>> getAllTenants(@RequestParam Integer pageNumber,
                                                                                  @RequestParam Integer pageSize,
                                                                                  @RequestParam(required = false) String search){

        return tenantService.getAllTenants(pageNumber,pageSize,search);
    }

    @DeleteMapping("/tenants/{id}")
    public ResponseEntity<CommonResponse> deleteTenant(@PathVariable("id") Long id){

        return tenantService.deleteTenants(id);

    }
}
