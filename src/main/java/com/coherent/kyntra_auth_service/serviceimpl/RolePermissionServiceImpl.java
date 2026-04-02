package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.PermissionResponseDto;
import com.coherent.kyntra_auth_service.model.Permissions;
import com.coherent.kyntra_auth_service.model.RolePermissions;
import com.coherent.kyntra_auth_service.model.Roles;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.PermissionsRepository;
import com.coherent.kyntra_auth_service.repository.RolePermissionsRepository;
import com.coherent.kyntra_auth_service.repository.RolesRepository;
import com.coherent.kyntra_auth_service.repository.UserRepository;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.RolePermissionService;
import com.coherent.kyntra_auth_service.dto.RolePermissionsDto;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;

import com.coherent.kyntra_auth_service.response.BaseResponse;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RolePermissionServiceImpl implements RolePermissionService {

    private final Logger log = LoggerFactory.getLogger(RolePermissionServiceImpl.class);

    private final RolePermissionsRepository rolePermissionsRepository;

    private final UserRepository userRepository;

    private final PermissionsRepository permissionsRepository;

    private final RolesRepository rolesRepository;

    public RolePermissionServiceImpl(RolePermissionsRepository rolePermissionsRepository, UserRepository userRepository, PermissionsRepository permissionsRepository,  RolesRepository rolesRepository) {
        this.rolePermissionsRepository = rolePermissionsRepository;
        this.userRepository = userRepository;
        this.permissionsRepository = permissionsRepository;
        this.rolesRepository = rolesRepository;

    }


    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createRolePermission(RolePermissionsDto rolePermissionsDto) {

        log.info("Role Permission Creating Method Started...");
        if(rolePermissionsDto==null){
            log.error("Role Permission Details Must not be null");
            throw new NullCheckException("Role Permission Details Must not be null");
        }
        if(rolePermissionsDto.getRoleId()==null){
            log.error("Role Id Must not be null");
            throw new NullCheckException("Role Id Must not be null");
        }
        if(rolePermissionsDto.getPermissionsId()==null){
            log.error("Permission Id Must not be null");
            throw new NullCheckException("Permission Id Must not be null");
        }
        RolePermissions permissions = new RolePermissions();

        permissions.setCreatedAt(LocalDateTime.now());
        permissions.setUpdatedAt(LocalDateTime.now());
        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info(" CreatedBy User not found for id : {}",rolePermissionsDto.getCreatedBy());
                    return new UserNotFoundException("Db Created User not found for id : " + rolePermissionsDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info(" UpdatedBy User not found for id : {} ",rolePermissionsDto.getUpdatedBy());
                    return new UserNotFoundException("Db Updated User not found for id : " + rolePermissionsDto.getUpdatedBy());
                });

        Permissions dbPermission = permissionsRepository.findByIdAndIsDeletedFalse(rolePermissionsDto.getPermissionsId())
                .orElseThrow(()->{
                    log.error("Db Modules Id : {}  Not Found ",rolePermissionsDto.getPermissionsId());
                    return new NotFoundException("Modules Id : {}  Not Found "+rolePermissionsDto.getPermissionsId());
                });

        Roles dbRole = rolesRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getRoleId()).orElseThrow(
                ()->{
                    log.error("Role Not Found for the id :{} ",rolePermissionsDto.getRoleId());
                    return new IdNotFoundException("Role Not Found for the id : " + rolePermissionsDto.getRoleId());
                }
        );
        permissions.setCreatedBy(dbCreatedByUser);
        permissions.setUpdatedBy(dbUpdatedByUser);
        permissions.setRole(dbRole);
        permissions.setPermissions(dbPermission);

        rolePermissionsRepository.save(permissions);
        log.info("Role Permission Creating Method Ended ...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS,CommonConstants.ROLE_PERMISSION+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateRolePermission(RolePermissionsDto rolePermissionsDto) {

        log.info("Role Permission Updating Method Started...");

        if(rolePermissionsDto==null){
            log.error("Updating Role Permission Details Must not be null ");
            throw new NullCheckException("Updating Role Permission Details Must not be null");
        }
        if(rolePermissionsDto.getRoleId()==null){
            log.error("Updating Role Id Must not be null");
            throw new NullCheckException("Updating Role Id Must not be null");
        }
        if(rolePermissionsDto.getPermissionsId()==null){
            log.error("Updating Permission Id Must not be null");
            throw new NullCheckException("Updating Permission Id Must not be null");
        }
        RolePermissions permissions = rolePermissionsRepository.findByIdAndIsDeletedFalse(rolePermissionsDto.getId())
                .orElseThrow(()->{
                    log.error("Updating Role Permission Id : {} not found ",rolePermissionsDto.getId());
                    return new NotFoundException("Updating Role Permission Id : " + rolePermissionsDto.getId() + "is not found ");
                });

        permissions.setCreatedAt(LocalDateTime.now());
        permissions.setUpdatedAt(LocalDateTime.now());
        Users dbCreatedByUser = userRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info("CreatedBy User not found for id : {}",rolePermissionsDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id : " + rolePermissionsDto.getCreatedBy());
                });

        Users dbUpdatedByUser = userRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getUpdatedBy())
                .orElseThrow(()->{
                    log.info("UpdatedBy User not found for id : {} ",rolePermissionsDto.getUpdatedBy());
                    return new UserNotFoundException("User not found for id : " + rolePermissionsDto.getUpdatedBy());
                });

        Permissions dbPermission = permissionsRepository.findByIdAndIsDeletedFalse(rolePermissionsDto.getPermissionsId())
                .orElseThrow(()->{
                    log.error(" Modules Id : {}  Not Found ",rolePermissionsDto.getPermissionsId());
                    return new NotFoundException("Modules Id : {}  Not Found "+rolePermissionsDto.getPermissionsId());
                });

        Roles dbRole = rolesRepository.findByIdAndIsActiveTrue(rolePermissionsDto.getRoleId()).orElseThrow(
                ()->{
                    log.error(" Role Not Found for the id :{} ",rolePermissionsDto.getRoleId());
                    return new IdNotFoundException("Role Not Found for the id : " + rolePermissionsDto.getRoleId());
                }
        );
        permissions.setCreatedBy(dbCreatedByUser);
        permissions.setUpdatedBy(dbUpdatedByUser);
        permissions.setRole(dbRole);
        permissions.setPermissions(dbPermission);

        rolePermissionsRepository.save(permissions);
        log.info("Role Permission Updating Method Ended ...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.ROLE_PERMISSION+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<RolePermissionsDto>> getRolePermission(Long id) {
        log.info("Role Permission Get Method Started...");
        RolePermissions rolePermissions = rolePermissionsRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(()->{
                    log.error(" Role Permission Id : {} not found ",id);
                    return new NotFoundException("Role Permission Get Id : "+id+" not found ");
                });

        BaseResponse<RolePermissionsDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,extractRolePermissionDto(rolePermissions));
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<RolePermissionsDto>, CountDto>>> getAllRolePermission(int page, int size) {
        log.info("Role Permission Get All Method Started...");
        List<RolePermissionsDto> result = new ArrayList<>();
        Pageable pageable = PageRequest.of(page, size);
        Page<RolePermissions> dbRolePermissionList = rolePermissionsRepository.findAll(pageable);

        if(!dbRolePermissionList.isEmpty()){
            for(RolePermissions rolePermissions : dbRolePermissionList.getContent()){
                result.add(extractRolePermissionDto(rolePermissions));
            }
        }else{
            log.error("Db List is empty !");
            throw new NullCheckException("Db List is empty !");
        }
        log.info("Role Permission Get All Method Ended...");
        PageResponse<List<RolePermissionsDto>,CountDto> pageResponse = new PageResponse<>();
        pageResponse.setTotalPages(dbRolePermissionList.getTotalPages());
        pageResponse.setData(result);
        pageResponse.setPage(dbRolePermissionList.getNumber());
        pageResponse.setHasNext(dbRolePermissionList.hasNext());
        pageResponse.setHasPrevious(dbRolePermissionList.hasPrevious());
        pageResponse.setTotalElements(dbRolePermissionList.getTotalElements());
        BaseResponse<PageResponse<List<RolePermissionsDto>,CountDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,pageResponse);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteRolePermission(Long id) {

        log.info("Role Permission Delete Method Started...");
        RolePermissions dbRolePermissions = rolePermissionsRepository.findById(id)
                .orElseThrow(()->{
                    log.error("Role Permission Id : {} not found ",id);
                    return new NotFoundException("Role Permission Id : "+id+" not found ");
                });
        dbRolePermissions.setDeleted(true);
        rolePermissionsRepository.save(dbRolePermissions);
        log.info("Role Permission Delete Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.ROLE_PERMISSION_ID+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    private RolePermissionsDto extractRolePermissionDto(RolePermissions rolePermissions){
        RolePermissionsDto rolePermissionsDto = new RolePermissionsDto();

        if(!rolePermissions.isDeleted()) {
            rolePermissionsDto.setId(rolePermissions.getId());
            rolePermissionsDto.setPermissionsId(rolePermissions.getPermissions().getId());
            rolePermissionsDto.setRoleId(rolePermissions.getRole().getId());
            rolePermissionsDto.setCreatedAt(rolePermissions.getCreatedAt());
            rolePermissionsDto.setUpdatedAt(rolePermissions.getUpdatedAt());
            rolePermissionsDto.setCreatedBy(rolePermissions.getCreatedBy().getId());
            rolePermissionsDto.setUpdatedBy(rolePermissions.getUpdatedBy().getId());
        }else{
            log.info("Role Permission Not Found");
            throw new NullCheckException("Role Permission Not Found");
        }
        return rolePermissionsDto;
    }

    public PermissionResponseDto extractPermissionResponseDto(RolePermissions rolePermissions){
        PermissionResponseDto permissionResponseDto = new PermissionResponseDto();
        permissionResponseDto.setId(rolePermissions.getId());
        permissionResponseDto.setPermissionName(rolePermissions.getPermissions().getPermissionName());
        return permissionResponseDto;
    }
}
