package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.ModulesDto;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.Modules;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.ModulesRepository;
import com.coherent.kyntra_auth_service.repository.UserRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.ModulesService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ModulesServiceImpl implements ModulesService {

    private final Logger log = LoggerFactory.getLogger(ModulesServiceImpl.class);

    private final ModulesRepository modulesRepository;

    private final UserRepository userRepository;

    public ModulesServiceImpl(ModulesRepository modulesRepository, UserRepository userRepository) {
        this.modulesRepository = modulesRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createModule(ModulesDto modulesDto) {

        log.info("Module Creating Method Started...");
        if (modulesDto == null) {
            log.error("Modules Details must not be null");
            throw new NullCheckException("Modules Details must not be null");
        }
        if (modulesDto.getModuleName() == null) {
            log.error("Modules Name must not be null");
            throw new NullCheckException("Modules Name must not be null");
        }
        if (modulesDto.getModuleCode() == null) {
            log.error("Modules code must not be null");
            throw new NullCheckException("Modules Code must not be null");
        }

        Modules modules = new Modules();
        modules.setModuleName(modulesDto.getModuleName());
        modules.setModuleCode(modulesDto.getModuleCode());
        modules.setCreatedAt(LocalDateTime.now());
        modules.setUpdatedAt(LocalDateTime.now());
        modules.setActive(true);
        modules.setDescription(modulesDto.getDescription());

        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(modulesDto.getCreatedBy())
                .orElseThrow(() -> {
                    log.info("Db User not found for id : {}", modulesDto.getCreatedBy());
                    return new UserNotFoundException("Db User not found for id : " + modulesDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(modulesDto.getUpdatedBy())
                .orElseThrow(() -> {
                    log.info("DB User not found for id : {}", modulesDto.getUpdatedBy());
                    return new UserNotFoundException("DB User not found for id : " + modulesDto.getUpdatedBy());
                });
        modules.setCreatedBy(dbCreatedByUser);
        modules.setUpdatedBy(dbUpdatedByUser);

        modulesRepository.save(modules);

        log.info(" Module Creating Method Ended...");


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.MODULE+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateModule(ModulesDto modulesDto) {

        log.info("Module Updating Method Started...");
        if (modulesDto == null) {
            log.error("Updating Modules Details must not be null");
            throw new NullCheckException("Modules Details must not be null");
        }
        if (modulesDto.getModuleName() == null) {
            log.error("Updating Modules Name must not be null");
            throw new NullCheckException("Modules Name must not be null");
        }
        if (modulesDto.getModuleCode() == null) {
            log.error("Updating Modules code must not be null");
            throw new NullCheckException("Modules Code must not be null");
        }

        Modules modules = modulesRepository.findByIdAndIsActiveTrue(modulesDto.getModuleId())
                .orElseThrow(() -> {
                    log.info("Db Module Id : {} Not Found ", modulesDto.getModuleId());
                    return new NotFoundException("Module not found for the id : " + modulesDto.getModuleId());
                });
        modules.setModuleName(modulesDto.getModuleName());
        modules.setModuleCode(modulesDto.getModuleCode());
        modules.setUpdatedAt(LocalDateTime.now());
        modules.setDescription(modulesDto.getDescription());

        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(modulesDto.getCreatedBy())
                .orElseThrow(() -> {
                    log.info(" Db User not found for id : {} ", modulesDto.getCreatedBy());
                    return new UserNotFoundException("Db User not found for id : " + modulesDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(modulesDto.getUpdatedBy())
                .orElseThrow(() -> {
                    log.info("User not found for id : {}", modulesDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id : " + modulesDto.getUpdatedBy());
                });
        modules.setCreatedBy(dbCreatedByUser);
        modules.setUpdatedBy(dbUpdatedByUser);

        modulesRepository.save(modules);

        log.info("Module Updating Method Ended...");


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.MODULE+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<ModulesDto>>  getModule(Long id) {

        log.info("Module Get Method Started...");
        if (id == null) {
            log.error("Module Id must not be null");
            throw new NullCheckException("Module Id must not be null");
        }
        Modules modules = modulesRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> {
                    log.error("Module Id : {} Not Found ", id);
                    return new NotFoundException("Module Id not found " + id);
                });


        if (!modules.isActive()) {
            log.error("Modules Id is Deleted ");
            throw new CustomException("Modules Id is Deleted ");
        }

        log.info("Modules Get Method Ended...");

        BaseResponse<ModulesDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,extractModulesDto(modules));
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<ModulesDto>>> getAllModules() {
        log.info("Module Get All Method Started...");

        List<Modules> dbModuleList = modulesRepository.findAll();
        List<ModulesDto> result = new ArrayList<>();

        if (!dbModuleList.isEmpty()) {
            for (Modules modules : dbModuleList) {
                if(modules.isActive()) {
                    result.add(extractModulesDto(modules));
                }
            }
        } else {
            log.error("Db List is null");
            throw new NullCheckException("Db List is null");
        }

        BaseResponse<List<ModulesDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteModules(Long id) {

        log.info("Module Delete Method Started...");
        if (id == null) {
            log.error("Deleting Module Id must not be null");
            throw new NullCheckException("Module Id must not be null");
        }
        Modules dbModules = modulesRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> {
                    log.error("Deleting Module Id : {} Not Found ", id);
                    return new NotFoundException("Deleting Module Id not found " + id);
                });

        dbModules.setActive(false);

        modulesRepository.save(dbModules);

        log.info("Modules Delete Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.MODULE_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    public ModulesDto extractModulesDto(Modules modules){
        ModulesDto modulesDto = new ModulesDto();
        modulesDto.setModuleId(modules.getId());
        modulesDto.setModuleCode(modules.getModuleCode());
        modulesDto.setModuleName(modules.getModuleName());
        modulesDto.setCreatedBy(modules.getCreatedBy().getId());
        modulesDto.setDescription(modules.getDescription());
        modulesDto.setCreatedAt(modules.getCreatedAt());
        modulesDto.setUpdatedAt(modules.getUpdatedAt());
        modulesDto.setUpdatedBy(modules.getUpdatedBy().getId());
        return modulesDto;
    }
}
