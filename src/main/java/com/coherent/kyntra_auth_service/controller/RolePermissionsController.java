package com.coherent.kyntra_auth_service.controller;


import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.RolePermissionsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.serviceimpl.RolePermissionServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RolePermissionsController {

    private final RolePermissionServiceImpl permissionService;

    public RolePermissionsController(RolePermissionServiceImpl permissionService) {
        this.permissionService = permissionService;
    }

    @PostMapping("/rolepermission")
    public ResponseEntity<BaseResponse<String>> createRolePermission(@RequestBody RolePermissionsDto permissionsDto){
        return permissionService.createRolePermission(permissionsDto);

    }

    @PutMapping("/rolepermission")
    public ResponseEntity<BaseResponse<String>> updateRolePermission(@RequestBody RolePermissionsDto permissionsDto){
        return permissionService.updateRolePermission(permissionsDto);

    }

    @GetMapping("/rolepermission")
    public ResponseEntity< BaseResponse<PageResponse<List<RolePermissionsDto>, CountDto>>> getAllRolePermission(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                                                @RequestParam(value = "size",defaultValue = "5")int size){
        return permissionService.getAllRolePermission(page,size);

    }
    @GetMapping("/rolepermission/{id}")
    public ResponseEntity< BaseResponse<RolePermissionsDto>> getRolePermission(@PathVariable("id")Long id){
        return permissionService.getRolePermission(id);

    }

    @DeleteMapping("/rolepermission/{id}")
    public ResponseEntity< BaseResponse<String>> deleteRolePermission(@PathVariable("id")Long id){
        return permissionService.deleteRolePermission(id);

    }
}
