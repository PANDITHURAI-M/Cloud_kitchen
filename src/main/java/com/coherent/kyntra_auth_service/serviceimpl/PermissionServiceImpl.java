package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.PermissionsDto;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.Modules;
import com.coherent.kyntra_auth_service.model.PermissionGroups;
import com.coherent.kyntra_auth_service.model.Permissions;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.ModulesRepository;
import com.coherent.kyntra_auth_service.repository.PermissionGroupsRepository;
import com.coherent.kyntra_auth_service.repository.PermissionsRepository;
import com.coherent.kyntra_auth_service.repository.UserRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.PermissionsService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionsService {

    private final PermissionsRepository permissionsRepository;

    private final UserRepository userRepository;

    private final ModulesRepository modulesRepository;

    private final PermissionGroupsRepository permissionGroupsRepository;

    private final Logger log = LoggerFactory.getLogger(PermissionServiceImpl.class);

    public PermissionServiceImpl(PermissionsRepository permissionsRepository, UserRepository userRepository, ModulesRepository modulesRepository, PermissionGroupsRepository permissionGroupsRepository) {
        this.permissionsRepository = permissionsRepository;
        this.userRepository = userRepository;
        this.modulesRepository = modulesRepository;
        this.permissionGroupsRepository = permissionGroupsRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createPermission(PermissionsDto permissionsDto) {

        log.info("Permission Creating Method Started...");

        validateDto(permissionsDto);
        Permissions permissions = new Permissions();

        permissions.setPermissionName(permissionsDto.getPermissionName());
        permissions.setPermissionCode(permissionsDto.getPermissionCode());
        permissions.setCreatedAt(LocalDateTime.now());
        permissions.setUpdatedAt(LocalDateTime.now());
        permissions.setDeleted(false);
        permissions.setDescription(permissionsDto.getDescription());


        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(permissionsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("CreatedBy User not found for id : {}",permissionsDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id :  " + permissionsDto.getCreatedBy());
                });


        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(permissionsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info("UpdatedBy User not found for id : {} ",permissionsDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id :  " + permissionsDto.getUpdatedBy());
                });

        Modules dbModules= modulesRepository.findByIdAndIsActiveTrue(permissionsDto.getModulesId())
                .orElseThrow(()->{
                    log.error(" Modules Id : {}  Not Found  ",permissionsDto.getModulesId());
                    return new NotFoundException("Modules Not Found Id :  "+permissionsDto.getModulesId());
                });

        PermissionGroups dbPermissionGroup = permissionGroupsRepository.findByIdAndIsDeletedFalse(permissionsDto.getGroupsId())
                .orElseThrow(()->{
                    log.error(" Permission Group Id : {}  Not Found  ",permissionsDto.getGroupsId());
                    return new NotFoundException("Permission Group Id : {}   Not Found "+permissionsDto.getGroupsId());
                });

        permissions.setCreatedBy(dbCreatedByUser);
        permissions.setUpdatedBy(dbUpdatedByUser);
        permissions.setModulesId(dbModules);
        permissions.setGroupsId(dbPermissionGroup);

        permissionsRepository.save(permissions);
        log.info("Permission Creating Method Ended...");


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.PERMISSIONS+CommonConstants.CREATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updatePermission(PermissionsDto permissionsDto) {

        log.info("Permission Updating Method Started...");

        validateDto(permissionsDto);
        Permissions permissions = permissionsRepository.findByIdAndIsDeletedFalse(permissionsDto.getId())
                .orElseThrow(()->{
                    log.error(" Permission Table returns null id : {} not found  ",permissionsDto.getId());
                    return new NotFoundException("Permission Table returns null , not id : {} found "+permissionsDto.getId());
                });

        permissions.setPermissionName(permissionsDto.getPermissionName());
        permissions.setPermissionCode(permissionsDto.getPermissionCode());
        permissions.setCreatedAt(LocalDateTime.now());
        permissions.setUpdatedAt(LocalDateTime.now());
        permissions.setDeleted(false);
        permissions.setDescription(permissionsDto.getDescription());

        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(permissionsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info(" CreatedBy User not found for id : {}",permissionsDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id : " + permissionsDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(permissionsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info(" UpdatedBy User not found for id : {} ",permissionsDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id : " + permissionsDto.getUpdatedBy());
                });

        Modules dbModules= modulesRepository.findByIdAndIsActiveTrue(permissionsDto.getModulesId())
                .orElseThrow(()->{
                    log.error("Modules Id : {}  Not Found  ",permissionsDto.getModulesId());
                    return new NotFoundException("Updating Modules Not Found Id : "+permissionsDto.getModulesId());
                });
        PermissionGroups dbPermissionGroup = permissionGroupsRepository.findByIdAndIsDeletedFalse(permissionsDto.getGroupsId())
                .orElseThrow(()->{
                    log.error("Modules Id : {}  Not Found ",permissionsDto.getGroupsId());
                    return new NotFoundException("Modules Id : {}  Not Found "+permissionsDto.getGroupsId());
                });

        permissions.setCreatedBy(dbCreatedByUser);
        permissions.setUpdatedBy(dbUpdatedByUser);
        permissions.setModulesId(dbModules);
        permissions.setGroupsId(dbPermissionGroup);


        permissionsRepository.save(permissions);
        log.info("Permission Updating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.PERMISSIONS+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PermissionsDto>>  getPermission(Long id) {
        log.info("Permission Get Method Started...");
        if(id == null){
            log.error("Permission Id must not be null");
            throw new NullCheckException("Permission Id must not be null");
        }

        Permissions dbPermissions =  permissionsRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.error("Permission Id : {} not found ",id);
                    return new NotFoundException("Permission Id "+id+" not found ");
                });
        log.info("Permission Get Method Ended...");

        BaseResponse<PermissionsDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS, extractPermissionDto(dbPermissions));
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<PermissionsDto>>> getAllPermission() {
        log.info("Permission Get All Method Started...");
        List<PermissionsDto> result = new ArrayList<>();

        List<Permissions> dbPermissionList = permissionsRepository.findAll();

        if(!dbPermissionList.isEmpty()){
            for(Permissions permissions : dbPermissionList){
                if(!permissions.isDeleted()) {
                    result.add(extractPermissionDto(permissions));
                }
            }
        }else{
            log.error("Permission Table is empty ");
            throw new NullCheckException("Permission Table is empty ");
        }

        log.info("Permission Get All Method Ended...");

        BaseResponse<List<PermissionsDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deletePermission(Long id) {

        log.info("Permission Delete Method Started...");

        if(id == null){
            log.error("Deleting Permission Id must not be null");
            throw new NullCheckException("Permission Id must not be null");
        }

        Permissions dbPermissions =  permissionsRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.error("Deleting Permission Id : {} not found ",id);
                    return new NotFoundException("Permission Id "+id+" not found ");
                });
        dbPermissions.setDeleted(true);

        permissionsRepository.save(dbPermissions);


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.PERMISSIONS_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    private PermissionsDto extractPermissionDto(Permissions permissions){

        PermissionsDto permissionsDto = new PermissionsDto();
        if(!permissions.isDeleted()) {
            permissionsDto.setId(permissions.getId());
            permissionsDto.setPermissionName(permissions.getPermissionName());
            permissionsDto.setPermissionCode(permissions.getPermissionCode());
            permissionsDto.setDescription(permissions.getDescription());
            permissionsDto.setCreatedAt(LocalDateTime.now());
            permissionsDto.setUpdatedAt(LocalDateTime.now());
            permissionsDto.setCreatedBy(permissions.getCreatedBy().getId());
            permissionsDto.setUpdatedBy(permissions.getUpdatedBy().getId());
            permissionsDto.setModulesId(permissions.getModulesId().getId());
            permissionsDto.setGroupsId(permissions.getGroupsId().getId());
        }
        return permissionsDto;
    }

    private void validateDto(PermissionsDto permissionsDto){

        if(permissionsDto==null){
            log.error("Permission Details must not be null");
            throw new NullCheckException("Permission Details must not be null");
        }
        if(permissionsDto.getPermissionCode()==null){
            log.error("Permission Code must not be null");
            throw new NullCheckException("Permission Code must not be null");
        }
        if(permissionsDto.getPermissionName()==null){
            log.error("Permission Name must not be null");
            throw new NullCheckException("Permission Name must not be null");
        }
        if(permissionsDto.getModulesId()==null){
            log.error("Modules Id must not be null");
            throw new NullCheckException("Modules Id must not be null");
        }
        if(permissionsDto.getGroupsId()==null){
            log.error("Permission Groups Id must not be null");
            throw new NullCheckException("Permission Groups Id must not be null");
        }


    }
}
