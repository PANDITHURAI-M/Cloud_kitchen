package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.PermissionGroupsDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.serviceimpl.PermissionGroupServiceImpl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PermissionGroupController {

    private final PermissionGroupServiceImpl permissionGroupService;

    public PermissionGroupController(PermissionGroupServiceImpl permissionGroupService) {
        this.permissionGroupService = permissionGroupService;
    }

    @PostMapping("/permissiongroups")
    public ResponseEntity<BaseResponse<String>> createPermissionGroup(@RequestBody PermissionGroupsDto permissionGroupsDto){
        return permissionGroupService.createPermissionGroup(permissionGroupsDto);
    }

    @PutMapping("/permissiongroups")
    public ResponseEntity<BaseResponse<String>> updatePermissionGroup(@RequestBody PermissionGroupsDto permissionGroupsDto){
        return permissionGroupService.updatePermissionGroup(permissionGroupsDto);
    }

    @GetMapping("/permissiongroups/{id}")
    public ResponseEntity<BaseResponse<PermissionGroupsDto>> updatePermissionGroup(@PathVariable("id") Long id){
        return permissionGroupService.getPermissionGroup(id);
    }

    @GetMapping("/permissiongroups")
    public ResponseEntity<BaseResponse<List<PermissionGroupsDto>>> getAllPermissionGroup(){
        return permissionGroupService.getAllPermissionGroup();
    }

    @DeleteMapping("/permissiongroups/{id}")
    public ResponseEntity<BaseResponse<String>> deletePermissionGroup(@PathVariable("id") Long id){
        return permissionGroupService.deletePermissionGroup(id);
    }
}
