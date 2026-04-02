package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateUserRoleDto;
import com.coherent.kyntra_auth_service.dto.GetUserRoleDto;
import com.coherent.kyntra_auth_service.dto.UpdateUserRoleDto;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.model.*;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.UserRoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class   UserRoleServiceImpl implements UserRoleService {

    private final UserRoleRepository userRoleRepository;
    private final RolesRepository rolesRepository;
    private final ClientRepository clientRepository;
    private final UsersRepository usersRepository;
    private final TenantsRepository tenantsRepository;

    public UserRoleServiceImpl(UserRoleRepository userRoleRepository, RolesRepository rolesRepository, ClientRepository clientRepository, UsersRepository usersRepository, TenantsRepository tenantsRepository) {
        this.userRoleRepository = userRoleRepository;
        this.rolesRepository = rolesRepository;
        this.clientRepository = clientRepository;
        this.usersRepository = usersRepository;
        this.tenantsRepository = tenantsRepository;
    }

    private static final Logger log = LoggerFactory.getLogger(UserRoleServiceImpl.class);


    @Override
    public ResponseEntity<CommonResponse> saveUserRole(CreateUserRoleDto createUserRoleDto) {

        log.info("user started saving");

        Optional<Users> users = usersRepository.findByIdAndIsActiveTrue(createUserRoleDto.getUserId());
        if (users.isEmpty()) {
            throw new CustomException("user is not Found");
        }

        Optional<Roles> role = rolesRepository.findByIdAndIsActiveTrue(createUserRoleDto.getRoleId());
        if (role.isEmpty()) {
            throw new CustomException("Role Not Found");
        }

        Optional<Client> client = clientRepository.findByIdAndIsDeletedFalse(createUserRoleDto.getClientId());
        if (client.isEmpty()) {
            throw new CustomException("client not Found");
        }

        Optional<Tenants> tenants = tenantsRepository.findByIdAndIsActiveTrue(createUserRoleDto.getTenantId());
        if(tenants.isEmpty()){
            throw  new CustomException("Tenants not found");
        }

        UserRole userRole = new UserRole();
        userRole.setUser(users.get());
        userRole.setRole(role.get());
        userRole.setClient(client.get());
        userRole.setTenant(tenants.get());
        userRole.setCreatedAt(LocalDateTime.now());
        userRole.setUpdatedAt(LocalDateTime.now());


        Long loginId = UserContextHolder.getUserDto().getId();

        Users user = usersRepository.findById(loginId)
                .orElseThrow(() -> new NotFoundException("userid is not found"));

        userRole.setCreatedBy(user.getId());
        userRole.setUpdatedBy(user.getId());

        userRole.setIsDeleted(Boolean.FALSE);

        userRoleRepository.save(userRole);

        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
        commonResponse.setMessage("userRole saved  Successfully");

        return ResponseEntity.ok(commonResponse);
    }

    @Override
    public ResponseEntity<CommonResponse> updateUserRole(UpdateUserRoleDto updateUserRoleDto) {

        if (updateUserRoleDto.getId() == null) {
            throw new IdNotFoundException("userRole Id must not be null ");
        }

        UserRole userRole = userRoleRepository.findById(updateUserRoleDto.getId()).
                orElseThrow(() -> {
                    log.error("UserRole not found with id: {}", updateUserRoleDto.getId());
                    return new CustomException("userRole not found in that Id");
                });

        if (updateUserRoleDto.getUserId() != null) {

            Users user = usersRepository.findByIdAndIsActiveTrue(updateUserRoleDto.getUserId())
                    .orElseThrow(() -> {
                        log.error("User not found with id: {}", updateUserRoleDto.getUserId());
                        return new CustomException("User not found with id: " + updateUserRoleDto.getUserId());
                    });

            userRole.setUser(user);
        }

        long roleId = updateUserRoleDto.getRoleId();
        Roles role = rolesRepository.findByIdAndIsActiveTrue(roleId).
                orElseThrow(() -> {
                    log.error("Role not found with id: {}", roleId);
                    return new CustomException("Role not found with id: " + roleId);
                });
        userRole.setRole(role);


        long clientId = updateUserRoleDto.getClientId();
        Client client = clientRepository.findByIdAndIsDeletedFalse(clientId).
                orElseThrow(() -> {
                    log.error("Client not found with id: {}", clientId);
                    return new CustomException("Client not found with id: " + clientId);
                });
        userRole.setClient(client);

        long tenantId = updateUserRoleDto.getTenantId();
        Tenants tenant= tenantsRepository.findByIdAndIsActiveTrue(tenantId).
                orElseThrow(() -> {
                    log.error("Tenant not found with id: {}", tenantId);
                    return new CustomException(" Tenant not found with id: " + tenantId);
                });
        userRole.setTenant(tenant);

        userRole.setUpdatedAt(LocalDateTime.now());

        userRoleRepository.save(userRole);
        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("userRole updated successfully");

        return ResponseEntity.ok(response);
    }

    @Override
    public BaseResponse<List<GetUserRoleDto>> getUserRoleByUserId(Long id) {

        log.info("userRole start generating");

        List<UserRole> userRoleList = userRoleRepository.findByUserId(id);
        List<GetUserRoleDto> getUserRoleDtoList = new ArrayList<>();

        GetUserRoleDto getUserRoleDto;
        for (UserRole userRole : userRoleList) {
            getUserRoleDto = new GetUserRoleDto();

            getUserRoleDto.setId(userRole.getId());
            getUserRoleDto.setRoleId(userRole.getRole().getId());
            getUserRoleDto.setClientId(userRole.getClient().getId());
            getUserRoleDto.setTenantId(userRole.getTenant().getId());
            getUserRoleDto.setUserId(userRole.getUser().getId());
            getUserRoleDto.setCreatedAt(userRole.getCreatedAt());
            getUserRoleDto.setUpdatedAt(userRole.getUpdatedAt());
            getUserRoleDto.setCreatedBy(userRole.getUser().getId());
            getUserRoleDto.setUpdatedBy(userRole.getUser().getId());
            getUserRoleDto.setIsDeleted(userRole.getIsDeleted());

            getUserRoleDtoList.add(getUserRoleDto);
        }

        log.info("get UserRole successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getUserRoleDtoList);
    }

    @Override
    public BaseResponse<PageResponse<List<GetUserRoleDto>, CountDto>> getAllUserRole(int page, int size) {

        log.info("getting all user roles ");
        Pageable pageable = PageRequest.of(page-1,size,Sort.Direction.ASC);
        Page<UserRole> userRoles = userRoleRepository.findAll(pageable);
        List<GetUserRoleDto> getUserRoleDtoList = new ArrayList<>();
        if (!userRoles.isEmpty()) {
            for (UserRole userRole : userRoles.getContent()) {
                if (userRole.getIsDeleted() == Boolean.FALSE) {
                    GetUserRoleDto getUserRoleDto = new GetUserRoleDto();

                    getUserRoleDto.setId(userRole.getId());
                    getUserRoleDto.setRoleId(userRole.getRole().getId());
                    getUserRoleDto.setClientId(userRole.getClient().getId());
                    getUserRoleDto.setTenantId(userRole.getTenant().getId());
                    getUserRoleDto.setUserId(userRole.getUser().getId());
                    getUserRoleDto.setCreatedAt(userRole.getCreatedAt());
                    getUserRoleDto.setUpdatedAt(userRole.getUpdatedAt());
                    getUserRoleDto.setCreatedBy(userRole.getUser().getId());
                    getUserRoleDto.setUpdatedBy(userRole.getUser().getId());
                    getUserRoleDto.setIsDeleted(Boolean.FALSE);
                    getUserRoleDtoList.add(getUserRoleDto);
                }
            }
        }
        log.info("getting list of userRole");
        PageResponse<List<GetUserRoleDto>,CountDto> pageResponse = new PageResponse<>();
        pageResponse.setTotalElements(userRoles.getTotalElements());
        pageResponse.setHasPrevious(userRoles.hasPrevious());
        pageResponse.setHasNext(userRoles.hasNext());
        pageResponse.setPage(userRoles.getNumber()+1);
        pageResponse.setTotalPages(userRoles.getTotalPages());
        pageResponse.setData(getUserRoleDtoList);
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,pageResponse);
    }

    @Override
    public ResponseEntity<CommonResponse> deleteByUserRole(Long id) {

        log.info("Deleting userRole id ");
        if (id == null) {
            log.error("null Id passed on this delete method");
            throw new NullCheckException("UserRole Id  is null");
        }

        UserRole userRole = userRoleRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("UserRole not found while deleting. Id: {}", id);
                    return new IdNotFoundException("Client Id not found: " + id);
                });


        userRole.setIsDeleted(Boolean.TRUE);
        userRoleRepository.save(userRole);

        log.info("UserRole  deleted successfully: {}", id);
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(200);
        commonResponse.setMessage("user Deleted Successfully");

        return ResponseEntity.ok(commonResponse);
    }
}

