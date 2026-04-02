package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.RolesDto;
import com.coherent.kyntra_auth_service.dto.UserDto;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.Roles;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.RolesRepository;
import com.coherent.kyntra_auth_service.repository.UserRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.RolesService;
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
public class RolesServiceImpl implements RolesService {

    private final ClientRepository clientRepository;

    private final UserRepository userRepository;

    private final RolesRepository rolesRepository;

    private final Logger log = LoggerFactory.getLogger(RolesServiceImpl.class);

    public RolesServiceImpl(ClientRepository clientRepository, UserRepository usersRepository, RolesRepository rolesRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = usersRepository;
        this.rolesRepository = rolesRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createRoles(RolesDto rolesDto) {

        log.info("Roles Creating Method Started...");

        if(rolesDto==null){
            log.error("Roles Details Must not be null");
            throw new NullCheckException("Roles Details Must not be null");
        }

        if(rolesDto.getRoleName()==null){
            log.error("Roles name Must not be null");
            throw new NullCheckException("Roles name Must not be null");
        }

        if(rolesDto.getRoleCode()==null){
            log.error("Roles Code Must not be null");
            throw new NullCheckException("Roles Code Must not be null");
        }

        if(rolesDto.getRoleType()==null){
            log.error("Roles Type Must not be null");
            throw new NullCheckException("Roles Type Must not be null");
        }

        if(rolesDto.getRoleScope()==null){
            log.error("Roles scope Must not be null");
            throw new NullCheckException("Roles scope Must not be null");
        }

        log.info("Roles Creation Started...");
        Roles roles = new Roles();

        roles.setRoleName(rolesDto.getRoleName());
        roles.setRoleCode(rolesDto.getRoleCode());
        roles.setRoleScope(roles.getRoleScope());
        roles.setRoleType(rolesDto.getRoleType());
        roles.setCreatedAt(LocalDateTime.now());
        roles.setDescription(rolesDto.getDescription());
        roles.setIsActive(true);
        roles.setIsDeleted(false);
        roles.setTenantId(rolesDto.getTenantId());
        roles.setUpdatedAt(LocalDateTime.now());

        UserDto userDto = UserContextHolder.getUserDto();
        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(rolesDto.getClientId())
                .orElseThrow(()->{
                    log.info("Client not found for id : {} ",rolesDto.getCreatedBy());
                    return new UserNotFoundException("User not found for Id : " + rolesDto.getCreatedBy());
                });
        Users dbUser = userRepository.findByIdAndIsActiveTrue(userDto.getId())
                .orElseThrow(()->{
                    log.info("User not found for id : {}",rolesDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id :" + rolesDto.getCreatedBy());
                });

        roles.setClientId(dbClient);
        roles.setCreatedBy(dbUser);
        roles.setUpdatedBy(dbUser);

        rolesRepository.save(roles);

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.ROLES+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateRoles(RolesDto rolesDto) {

        log.info("Roles Updating Method Started...");

        if(rolesDto==null){
            log.error("Roles Details Must not be null ");
            throw new NullCheckException("Roles Details Must not be null");
        }

        if(rolesDto.getRoleName()==null){
            log.error("Roles name Must not be null ");
            throw new NullCheckException("Roles name Must not be null");
        }

        if(rolesDto.getRoleCode()==null){
            log.error("Roles Code Must not be null ");
            throw new NullCheckException("Roles Code Must not be null");
        }

        if(rolesDto.getRoleType()==null){
            log.error("Roles Type Must not be null ");
            throw new NullCheckException("Roles Type Must not be null");
        }

        if(rolesDto.getRoleScope()==null){
            log.error("Roles scope Must not be null ");
            throw new NullCheckException("Roles scope Must not be null");
        }


        Roles roles= rolesRepository.findByIdAndIsActiveTrue(rolesDto.getId())
                .orElseThrow(()->{
                    log.error(" Roles Not Found ");
                    return new IdNotFoundException("Roles Not Found");
                });
        roles.setRoleName(rolesDto.getRoleName());
        roles.setRoleCode(rolesDto.getRoleCode());
        roles.setRoleScope(roles.getRoleScope());
        roles.setRoleType(rolesDto.getRoleType());
        roles.setCreatedAt(LocalDateTime.now());
        roles.setDescription(rolesDto.getDescription());
        roles.setIsActive(true);
        roles.setTenantId(rolesDto.getTenantId());
        roles.setUpdatedAt(LocalDateTime.now());

        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(rolesDto.getClientId())
                .orElseThrow(()->{
                    log.info(" Client not found for id : {} ",rolesDto.getCreatedBy());
                    return new UserNotFoundException("Client not found for id : " + rolesDto.getClientId());
                });
        Users dbUser = userRepository.findByIdAndIsActiveTrue(rolesDto.getCreatedBy())
                .orElseThrow(()->{
                    log.info(" User not found for id : {}",rolesDto.getCreatedBy());
                    return new UserNotFoundException("User not found for id : " + rolesDto.getCreatedBy());
                });

        roles.setClientId(dbClient);
        roles.setUpdatedBy(dbUser);

        rolesRepository.save(roles);

        log.info("Roles Updating Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.ROLE_ID+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<RolesDto>>  getRoles(Long id) {
        log.info("Get Roles Method Started...");

        if(id==null){
            log.error("Role Id must not be null");
            throw new NullCheckException("Role Id must not be null");
        }
        Roles roles= rolesRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(()->{
                    log.error("Roles Not Found ");
                    return new IdNotFoundException("Roles Not Found");
                });

        RolesDto rolesDto = getRolesDto(roles);
        log.info("Get Roles Method Ended...");

        BaseResponse<RolesDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,rolesDto);
        return ResponseEntity.ok(response);
    }


    @Override
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<RolesDto>,CountDto>>>  getAllRoles(int page, int size, String search) {

        log.info("Get All Roles Method Started...");

        Pageable pageable = PageRequest.of(page-1,size);
        log.info("Pagination success");
        Page<Roles> dbRoleList=null;
        List<RolesDto> result = new ArrayList<>();
        if(!search.isBlank()){
            dbRoleList=rolesRepository.findBySearch(pageable,"%"  +search.toUpperCase()+"%");
        }else{
            dbRoleList=rolesRepository.findAll(pageable);
        }
        log.info("repository call success");
        if(!dbRoleList.isEmpty()){
            for(Roles roles : dbRoleList.getContent()){
                if(Boolean.TRUE==roles.getIsActive()) {
                    RolesDto rolesDto = getRolesDto(roles);
                    result.add(rolesDto);
                }
            }
        }else{
            log.error("Db Roles List is Empty ");
            throw new NullCheckException("Db Roles List is Empty");
        }
        Object dbCount = rolesRepository.findCounts();
        Object[] objectArray =(Object[]) dbCount;
        CountDto countDto = new CountDto();
        countDto.setTotalCount(((Number)objectArray[0]).longValue());
        countDto.setActiveCount(((Number)objectArray[1]).longValue());
        countDto.setInActiveCount(((Number)objectArray[2]).longValue());

        PageResponse<List<RolesDto>,CountDto> pageResponse = new PageResponse<>();
        pageResponse.setData(result);
        pageResponse.setTotalPages(dbRoleList.getTotalPages());
        pageResponse.setHasNext(dbRoleList.hasNext());
        pageResponse.setHasPrevious(dbRoleList.hasPrevious());
        pageResponse.setPage(dbRoleList.getNumber()+1);
        pageResponse.setTotalElements(dbRoleList.getTotalElements());
        pageResponse.setCounts(countDto);

        BaseResponse<PageResponse<List<RolesDto>,CountDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,pageResponse);
        log.info("Get All Method Ended...");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteRoles(Long id) {
        log.info("Delete Method Started...");
        Roles dbRole = rolesRepository.findByIdAndIsActiveTrue(id).orElseThrow(
                ()->{
                    log.error("Role Not Found for the id :{} ",id);
                    return new IdNotFoundException("Role Not Found for the id : " + id);
                }
        );
        dbRole.setIsDeleted(true);
        rolesRepository.save(dbRole);

        log.info("Delete Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.ROLE_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }
    private static RolesDto getRolesDto(Roles roles) {
        RolesDto rolesDto = new RolesDto();
        if(Boolean.TRUE== roles.getIsActive()) {
            rolesDto.setId(roles.getId());
            rolesDto.setRoleName(roles.getRoleName());
            rolesDto.setRoleCode(roles.getRoleCode());
            rolesDto.setRoleScope(roles.getRoleScope());
            rolesDto.setRoleType(roles.getRoleType());
            rolesDto.setCreatedAt(roles.getCreatedAt());
            rolesDto.setDescription(roles.getDescription());
            rolesDto.setClientId(roles.getClientId().getId());
            rolesDto.setTenantId(roles.getTenantId());
            rolesDto.setUpdatedAt(roles.getUpdatedAt());
            rolesDto.setCreatedBy(roles.getCreatedBy()!=null?roles.getCreatedBy().getId():null);
            rolesDto.setUpdatedBy(roles.getUpdatedBy()!=null?roles.getUpdatedBy().getId():null
            );
        }else{

            throw new NotFoundException("Roles Not Found ");
        }
        return rolesDto;
    }

}
