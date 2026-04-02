package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.ModulesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.serviceimpl.ModulesServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ModulesController {

    private final ModulesServiceImpl modulesService;

    public ModulesController(ModulesServiceImpl modulesService) {
        this.modulesService = modulesService;
    }

    @PostMapping("/modules")
    public ResponseEntity<BaseResponse<String>> createModule(@RequestBody ModulesDto modulesDto){
        return modulesService.createModule(modulesDto);

    }

    @PutMapping("/modules")
    public ResponseEntity<BaseResponse<String>> updateModule(@RequestBody ModulesDto modulesDto){
        return modulesService.updateModule(modulesDto);

    }

    @GetMapping("/modules/{id}")
    public ResponseEntity<BaseResponse<ModulesDto>> getModule(@PathVariable("id")Long id ){
        return modulesService.getModule(id);

    }

    @GetMapping("/modules")
    public ResponseEntity<BaseResponse<List<ModulesDto>>> getModule( ){
        return modulesService.getAllModules();

    }

    @DeleteMapping("/modules/{id}")
    public ResponseEntity<BaseResponse<String>> deleteModule(@PathVariable("id")Long id ){
        return modulesService.deleteModules(id);

    }

}
