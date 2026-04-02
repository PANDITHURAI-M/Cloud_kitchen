package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ModulesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ModulesService {

    ResponseEntity<@NonNull BaseResponse<String>> createModule(ModulesDto modulesDto);

    ResponseEntity<@NonNull BaseResponse<String>> updateModule(ModulesDto modulesDto);

    ResponseEntity<@NonNull BaseResponse<ModulesDto>>  getModule(Long id);

    ResponseEntity<@NonNull BaseResponse<List<ModulesDto>>> getAllModules();

    ResponseEntity<@NonNull BaseResponse<String>>  deleteModules(Long id);
}
