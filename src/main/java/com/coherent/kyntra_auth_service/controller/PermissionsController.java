package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.PermissionsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.serviceimpl.PermissionServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PermissionsController {

    private final PermissionServiceImpl permissionService;

    public PermissionsController(PermissionServiceImpl permissionService) {
        this.permissionService = permissionService;
    }

    @PostMapping("/permissions")
    public ResponseEntity<BaseResponse<String>> createPermission(@RequestBody PermissionsDto permissionsDto){
        return permissionService.createPermission( permissionsDto);

    }

    @PutMapping("/permissions")
    public ResponseEntity<BaseResponse<String>> updatePermission(@RequestBody PermissionsDto permissionsDto){
        return permissionService.updatePermission( permissionsDto);
    }

    @GetMapping("/permissions/{id}")
    public ResponseEntity<BaseResponse<PermissionsDto>> getPermission(@PathVariable("id")Long id ){
        return permissionService.getPermission( id);

    }

    @GetMapping("/permissions")
    public ResponseEntity<BaseResponse<List<PermissionsDto>>> getAllPermission(){
        return permissionService.getAllPermission();

    }

    @DeleteMapping("/permissions/{id}")
    public ResponseEntity<BaseResponse<String>> deletePermission(@PathVariable("id")Long id ){
        return permissionService.deletePermission( id);

    }
}
