package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.PermissionGroupsDto;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.Modules;
import com.coherent.kyntra_auth_service.model.PermissionGroups;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.ModulesRepository;
import com.coherent.kyntra_auth_service.repository.PermissionGroupsRepository;
import com.coherent.kyntra_auth_service.repository.UserRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.PermissionGroupsService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionGroupServiceImpl implements PermissionGroupsService {


    private final PermissionGroupsRepository permissionGroupsRepository;

    private final UserRepository userRepository;

    private final ModulesRepository modulesRepository;

    private final Logger log = LoggerFactory.getLogger(PermissionGroupServiceImpl.class);

    public PermissionGroupServiceImpl(PermissionGroupsRepository permissionGroupsRepository, UserRepository userRepository, ModulesRepository modulesRepository) {
        this.permissionGroupsRepository = permissionGroupsRepository;
        this.userRepository = userRepository;
        this.modulesRepository = modulesRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>>  createPermissionGroup(PermissionGroupsDto permissionGroupsDto) {
        log.info("PermissionGroup Creation Method Started...");

        if(permissionGroupsDto==null){
            log.error("Creating Permission Details Must not be null ");
            throw new NullCheckException("Permission Details Must not be null ");
        }
        if(permissionGroupsDto.getGroupName()==null){
            log.error("Creating Permission Group Name  Must not be null");
            throw new NullCheckException("Group Name Must not be null ");
        }
        if(permissionGroupsDto.getModuleId()==null){
            log.error("Creating Permission Module Id Must not be null");
            throw new NullCheckException("Module Id Must not be null ");
        }
        PermissionGroups permissionGroups = new PermissionGroups();
        permissionGroups.setGroupName(permissionGroupsDto.getGroupName());
        permissionGroups.setDescription(permissionGroupsDto.getDescription());
        permissionGroups.setCreatedAt(LocalDateTime.now());
        permissionGroups.setUpdatedAt(LocalDateTime.now());

        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info(" User not found for id : {}",permissionGroupsDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id :  " + permissionGroupsDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info("User not found for id : {}",permissionGroupsDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id :" + permissionGroupsDto.getUpdatedBy());
                });

        Modules dbModules= modulesRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getModuleId())
                .orElseThrow(()->{
                    log.error("Modules Id : {}  Not Found  ",permissionGroupsDto.getModuleId());
                    return new NotFoundException("Modules Id : {}  Not Found "+permissionGroupsDto.getModuleId());
                });
        permissionGroups.setModuleId(dbModules);
        permissionGroups.setCreatedBy(dbCreatedByUser);
        permissionGroups.setUpdatedBy(dbUpdatedByUser);

        permissionGroupsRepository.save(permissionGroups);
        log.info("Permission Group Created Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.PERMISSION_GROUPS+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public  ResponseEntity<@NonNull BaseResponse<String>>  updatePermissionGroup(PermissionGroupsDto permissionGroupsDto) {
        log.info("PermissionGroup Updation Method Started...");

        if(permissionGroupsDto==null){
            log.error("Updating Permission Details Must not be null");
            throw new NullCheckException("Permission Details Must not be null ");
        }
        if(permissionGroupsDto.getGroupName()==null){
            log.error("Updating Group name Must not be null ");
            throw new NullCheckException("Group Name Must not be null ");
        }
        if(permissionGroupsDto.getModuleId()==null){
            log.error("Updating Permission Module Id Must not be null ");
            throw new NullCheckException("Module Id Must not be null ");
        }

        PermissionGroups permissionGroups = permissionGroupsRepository.findById(permissionGroupsDto.getId())
                .orElseThrow(()->{
                    log.info(" Permission Group not found for id : {}",permissionGroupsDto.getCreatedBy());
                    return new NotFoundException("Permission Group not found for id :  " + permissionGroupsDto.getCreatedBy());
                });
        permissionGroups.setGroupName(permissionGroupsDto.getGroupName());
        permissionGroups.setDescription(permissionGroupsDto.getDescription());
        permissionGroups.setCreatedAt(LocalDateTime.now());
        permissionGroups.setUpdatedAt(LocalDateTime.now());

        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("CreatedBy User not found for id : {}",permissionGroupsDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id : " + permissionGroupsDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info("UpdatedBy User not found for id : {} ",permissionGroupsDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id : " + permissionGroupsDto.getUpdatedBy());
                });

        Modules dbModules= modulesRepository.findByIdAndIsActiveTrue(permissionGroupsDto.getModuleId())
                .orElseThrow(()->{
                    log.error(" Modules Id : {}  Not Found  ",permissionGroupsDto.getModuleId());
                    return new NotFoundException("Modules Id : {}  Not Found "+permissionGroupsDto.getModuleId());
                });
        permissionGroups.setModuleId(dbModules);

        permissionGroups.setCreatedBy(dbCreatedByUser);
        permissionGroups.setUpdatedBy(dbUpdatedByUser);

        permissionGroupsRepository.save(permissionGroups);
        log.info("Permission Group Updating Method Ended...");


        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.FEATURE+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PermissionGroupsDto>>  getPermissionGroup(Long id) {
        log.info("Get Permission Group Method Started...");
        if(id==null){
            log.error("Permission Group Must not be null ");
        }
        PermissionGroups dbPermissionGroups = permissionGroupsRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info("Permission Group not found for id : {} ",id);
                    return new NotFoundException("Permission Group not found for id : " + id);
                });

        BaseResponse<PermissionGroupsDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,  getPermissionDto(dbPermissionGroups));
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<PermissionGroupsDto>>> getAllPermissionGroup() {
        log.info("Get All Permission Group Method Started...");


        List<PermissionGroupsDto> result = new ArrayList<>();
        List<PermissionGroups> dbPermissionList = permissionGroupsRepository.findAll();
        if (!dbPermissionList.isEmpty()){
            for(PermissionGroups permissionGroups : dbPermissionList){
                if(!permissionGroups.isDeleted()) {
                    PermissionGroupsDto permissionGroupsDto = getPermissionDto(permissionGroups);
                    result.add(permissionGroupsDto);
                }
            }
        }else{
            log.error("Permission Group table in Db Returns Null");
            throw new NullPointerException("Permission Group table in Db Returns Null");
        }
        log.info("Get All Permission Group Method Ended...");

        BaseResponse<List<PermissionGroupsDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deletePermissionGroup(Long id) {
        if(id==null){
            log.error("Permission Group Id Must not be null");
            throw new NullCheckException("Permission Group Id Must not be null");
        }
        PermissionGroups dbPermissionGroups = permissionGroupsRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.info("Deleting Permission Group not found for id : {} ",id);
                    return new NotFoundException("Permission Group not found for id : " + id);
                });
        dbPermissionGroups.setDeleted(true);
        permissionGroupsRepository.save(dbPermissionGroups);
        log.info("Permission Group Id Must not be null");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.PERMISSION_GROUPS_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    private PermissionGroupsDto getPermissionDto(PermissionGroups groups){
        PermissionGroupsDto permissionGroupsDto = new PermissionGroupsDto();

        permissionGroupsDto.setGroupName(groups.getGroupName());
        permissionGroupsDto.setDescription(groups.getDescription());
        permissionGroupsDto.setModuleId(groups.getModuleId().getId());
        permissionGroupsDto.setCreatedAt(groups.getCreatedAt());
        permissionGroupsDto.setUpdatedAt(groups.getUpdatedAt());
        permissionGroupsDto.setCreatedBy(groups.getCreatedBy().getId());
        permissionGroupsDto.setUpdatedBy(groups.getUpdatedBy().getId());

        return permissionGroupsDto;
    }
}
