package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.RolesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.serviceimpl.RolesServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RolesController {

    private final RolesServiceImpl rolesService;

    public RolesController(RolesServiceImpl rolesService) {
        this.rolesService = rolesService;
    }

    @PostMapping("/roles")
    public ResponseEntity<BaseResponse<String>> createRoles(@RequestBody RolesDto rolesDto){
        return rolesService.createRoles(rolesDto);

    }

    @PutMapping("/roles")
    public ResponseEntity<BaseResponse<String>> updateRoles(@RequestBody RolesDto rolesDto){
        return rolesService.updateRoles(rolesDto);
    }

    @GetMapping("/roles/{id}")
    public ResponseEntity<BaseResponse<RolesDto>> getRoles(@PathVariable("id")Long id ){
        return rolesService.getRoles(id);

    }

    @GetMapping("/roles")
    public ResponseEntity<BaseResponse<PageResponse<List<RolesDto>, CountDto>>> getAllRoles(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                            @RequestParam(value = "size",defaultValue = "5")int size,
                                                                                            @RequestParam(value = "search",defaultValue = "",required = false)String search){
        return rolesService.getAllRoles(page,size,search);
    }

    @DeleteMapping("/roles/{id}")
    public ResponseEntity<BaseResponse<String>> deleteRoles(@PathVariable("id")Long id ){

        return rolesService.deleteRoles(id);
    }
}
