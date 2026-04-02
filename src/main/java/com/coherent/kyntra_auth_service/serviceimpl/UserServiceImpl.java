package com.coherent.kyntra_auth_service.serviceimpl;


import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.enums.SsoProvider;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.*;
import com.coherent.kyntra_auth_service.producer.UserEventProducer;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.UserService;
import jakarta.transaction.Transactional;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {


    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserEventProducer producer;
    private final TenantsRepository tenantsRepository;
    private final ClientRepository clientRepository;
    private final RolesRepository rolesRepository;
    private final UserRoleRepository userRoleRepository;
    private final JavaMailSender mailSender;



    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UsersRepository usersRepository, PasswordEncoder passwordEncoder, UserEventProducer producer, TenantsRepository tenantsRepository, ClientRepository clientRepository, RolesRepository rolesRepository, UserRoleRepository userRoleRepository, JavaMailSender mailSender) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.producer = producer;
        this.tenantsRepository = tenantsRepository;
        this.clientRepository = clientRepository;
        this.rolesRepository = rolesRepository;
        this.userRoleRepository = userRoleRepository;
        this.mailSender = mailSender;
    }


    @Override
    @Transactional
    public ResponseEntity<CommonResponse> saveUser(UserSignupDto userSignupDto) {

        log.info("Saving new user with email: {}", userSignupDto.getEmail());


        Long loginId = UserContextHolder.getUserDto()==null ? null :UserContextHolder.getUserDto().getId();


        Users users = new Users();

        if (usersRepository.findByEmail(userSignupDto.getEmail()).isPresent()) {
            throw new CustomException("Email already exists");
        }
        users.setEmail(userSignupDto.getEmail());

        String randomPassword = generateRandomPassword();
        users.setPasswordHash(passwordEncoder.encode(randomPassword));

        users.setFirstName(userSignupDto.getFirstName());
        users.setLastName(userSignupDto.getLastName());
        users.setSsoProvider(SsoProvider.SELF);
        users.setPhoneNumber(userSignupDto.getPhoneNumber());
        users.setIsActive(true);
        users.setIsEmailVerified(Boolean.FALSE);
        users.setIsPhoneVerified(Boolean.FALSE);
        users.setLastLoginAt(LocalDateTime.now());
        users.setTwoFactorEnabled(Boolean.FALSE);
        users.setFailedLoginAttempts(0);
        users.setAccountLockedUntil(null);
        users.setCreatedAt(LocalDateTime.now());
        users.setStatus(userSignupDto.getStatus());


        if (loginId != null) {
            users.setCreatedBy(loginId);
        }
        users.setIsDeleted(Boolean.FALSE);

        usersRepository.save(users);

        Optional<Roles>  roles=rolesRepository.findByIdAndIsActiveTrue(userSignupDto.getRoleId());


        Optional<Client> client = clientRepository.findById(userSignupDto.getClientId());

       Optional<Tenants> tenants = tenantsRepository.findByIdAndIsActiveTrue(userSignupDto.getTenantId());

        UserRole userRole = new UserRole();

        userRole.setUser(users);

        userRole.setRole(
                roles.orElseThrow(() -> new CustomException("Role not found"))
        );

        userRole.setClient(
                client.orElseThrow(() -> new CustomException("Client not found"))
        );

        if (userSignupDto.getTenantId() != null) {

            userRole.setTenant(
                    tenants.orElseThrow(() -> new IllegalArgumentException("Tenant not found"))
            );
        } else {
            userRole.setTenant(null);
        }


        userRoleRepository.save(userRole);

        String userName = users.getFirstName() + " "+ users.getLastName();
        sendCredentialsMail(users.getEmail(), randomPassword,userName);

        log.info("User saved successfully with id: {}", users.getId());

        CommonResponse commonResponse = new CommonResponse();

        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        commonResponse.setMessage("user signup successfully");


        return ResponseEntity.ok(commonResponse);
    }

    private String generateRandomPassword() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";
        int length = 8;

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }
        return password.toString();
    }


    private void sendCredentialsMail(String toEmail, String password, String userName) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noreply@coherent.in");
        message.setTo(toEmail);
        message.setSubject("Your Account Login Credentials");
        message.setText(
                "Hello " + userName + ",\n\n" +
                        "Your account has been created successfully.\n\n" +
                        "Email: " + toEmail + "\n" +
                        "Password: " + password + "\n\n" +
                        "Please login and change your password.\n\n" +
                        "Thanks,\nTeam"
        );

        mailSender.send(message);
    }


    @Override
    public ResponseEntity<CommonResponse> updateUser(UserUpdateDto userUpdateDto) {


        log.info("Updating user with id: {}", userUpdateDto.getId());

        Users user = usersRepository.findByIdAndIsActiveTrue(userUpdateDto.getId())
                .orElseThrow(() -> {
                    log.error("User not found with id {}", userUpdateDto.getId());
                    return new UserNotFoundException("user not Found " + userUpdateDto.getId());
                });

        user.setStatus(userUpdateDto.getStatus());




        usersRepository.save(user);


        log.info("User updated successfully: {}", userUpdateDto.getId());

        CommonResponse commonResponse = new CommonResponse();

        commonResponse.setStatus(200);
        commonResponse.setMessage("user updated successfully");
        return ResponseEntity.ok(commonResponse);
    }

    @Override
    public BaseResponse<GetUserDto> getById(Long id) {

        log.info("Fetching user by id: {}", id);

        Users user = usersRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> {
                    log.error("User not found");
                    return new UserNotFoundException("user not Found");
                });

        GetUserDto getUserDto = new GetUserDto();
        getUserDto.setId(user.getId());
        getUserDto.setEmail(user.getEmail());
        getUserDto.setFirstName(user.getLastName());
        getUserDto.setPhoneNumber(user.getPhoneNumber());
        getUserDto.setSsoProvider(user.getSsoProvider());
        getUserDto.setSsoProviderSubject(user.getSsoProviderSubject());
        getUserDto.setProfileImageUrl(user.getProfileImageUrl());
        getUserDto.setIsActive(user.getIsActive());
        getUserDto.setIsEmailVerified(user.getIsEmailVerified());
        getUserDto.setIsPhoneVerified(user.getIsPhoneVerified());
        getUserDto.setLastLoginAt(user.getLastLoginAt());
        getUserDto.setLastLoginIp(user.getLastLoginIp());
        getUserDto.setTwoFactorEnabled(user.getTwoFactorEnabled());
        getUserDto.setFailedLoginAttempts(user.getFailedLoginAttempts());
        getUserDto.setAccountLockedUntil(user.getAccountLockedUntil());
        getUserDto.setCreatedAt(user.getCreatedAt());
        getUserDto.setUpdatedAt(user.getUpdatedAt());
        getUserDto.setCreatedBy(user.getCreatedBy());
        getUserDto.setUpdatedBy(user.getUpdatedBy());
        getUserDto.setIsDeleted(user.getIsDeleted());

        BaseResponse<GetUserDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getUserDto);
        log.debug("User data returned for id {}", id);
        return response;
    }

    @Override
    public BaseResponse<PageResponse<List<ClientAndTenantDto>,CountDto>> getAllList(
            Integer pageNumber,
            Integer pageSize,
            String search,
            String status,
            String type) {

        Pageable pageable;
        pageable = getPageable(pageNumber, pageSize);

        PageResponse<List<ClientAndTenantDto>,CountDto> pageResponse = new PageResponse<>();
        List<ClientAndTenantDto> dtoList = new ArrayList<>();

         Long clientRoleId = 3L;
         Long tenantRoleId = 2L;
        Long staffRoleId = 4L;


        if ("Clients".equalsIgnoreCase(type)) {

            Page<UserRole> clientUsers =
                    userRoleRepository.findUser(clientRoleId, search, status, pageable);

            for (UserRole  userRole  : clientUsers.getContent()) {
                dtoList.add(mapClientToDto(userRole));
            }

            setPageDetails(pageResponse, clientUsers);

        } else if ("Tenants".equalsIgnoreCase(type)) {

            Page<UserRole> tenantsUsers = userRoleRepository.findUserTenant(tenantRoleId,search,status,pageable);


            for (UserRole  userRole : tenantsUsers.getContent()) {
                dtoList.add(mapTenantToDto(userRole));
            }

            setPageDetails(pageResponse, tenantsUsers);
        }
        else if ("Staffs".equalsIgnoreCase(type)){

            extracted(search, status, staffRoleId, pageable, dtoList, pageResponse);

        }


        else if ("All".equalsIgnoreCase(type)) {

        List<UserRole> userRoleList = userRoleRepository.searchUserAndClientsByList(clientRoleId,search,status);

        for (UserRole  userRole : userRoleList) {
            dtoList.add(mapClientToDto(userRole));
        }

        List<UserRole> tenantsPage = userRoleRepository.searchUserAndTenantsByList(tenantRoleId,search,status);

        for (UserRole  userRole : tenantsPage) {
            dtoList.add(mapTenantToDto(userRole));
        }

            List<UserRole> staffPage =
                    userRoleRepository.searchUserAndStaffByList(staffRoleId, search, status);

            for (UserRole userRole : staffPage) {
                dtoList.add(mapTenantToDto(userRole));
            }

    }

        pageResponse.setData(dtoList);

        log.info("Fetching List of users successfully");
        return new BaseResponse<>(
                CommonConstants.STATUS_SUCCESS_CODE,
                CommonConstants.SUCCESS,
                pageResponse
        );
    }

    private void extracted(String search, String status, Long staffRoleId, Pageable pageable, List<ClientAndTenantDto> dtoList, PageResponse<List<ClientAndTenantDto>,CountDto> pageResponse) {
        Page<UserRole> staffUsers =
                userRoleRepository.findStaffUsers(staffRoleId, search, status, pageable);

        for (UserRole userRole : staffUsers.getContent()) {
            dtoList.add(mapTenantToDto(userRole));
        }
        setPageDetails(pageResponse, staffUsers);
    }

    @NotNull
    private static Pageable getPageable(Integer pageNumber, Integer pageSize) {
        Pageable pageable;
        if (pageNumber == null || pageSize == null) {
            pageable = Pageable.unpaged();
        } else {
            pageable = PageRequest.of(pageNumber - 1, pageSize);
        }
        return pageable;
    }

    private void setPageDetails(PageResponse<?,?> response, Page<?> page) {
        response.setPage(page.getNumber());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages()+1);
        response.setHasNext(page.hasNext());
        response.setHasPrevious(page.hasPrevious());
    }
    private ClientAndTenantDto mapClientToDto(UserRole userRole) {

        return getClientAndTenantDto(userRole);
    }


    private ClientAndTenantDto mapTenantToDto(UserRole userRole) {
        return getClientAndTenantDto(userRole);
    }

    @NotNull
    private static ClientAndTenantDto getClientAndTenantDto(UserRole userRole) {
        ClientAndTenantDto dto = new ClientAndTenantDto();

        dto.setId(userRole.getUser().getId());
        dto.setFirstName(userRole.getUser().getFirstName());
        dto.setLastName(userRole.getUser().getLastName());

        dto.setClientName(
                userRole.getClient() != null
                        ? userRole.getClient().getClientName()
                        : null
        );

        dto.setTenantName(
                userRole.getTenant() != null
                        ? userRole.getTenant().getTenantName()
                        : null
        );

        dto.setRole(userRole.getRole().getRoleName());
        dto.setEmail(userRole.getUser().getEmail());
        dto.setPhoneNumber(userRole.getUser().getPhoneNumber());
        dto.setStatus(userRole.getUser().getStatus());

        return dto;
    }


    @Override
    public ResponseEntity<CommonResponse> deleteUser(Long id) {

        log.warn("Deleting user with id: {}", id);
        if (id == null) {
            log.error("Null ID passed to deleteUser");
            throw new NullCheckException("Client Id must not be null");
        }


        Users user = usersRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found while deleting. Id: {}", id);
                    return new IdNotFoundException("Client Id not found: " + id);
                });


        user.setIsDeleted(Boolean.TRUE);
        user.setIsActive(false);
        usersRepository.save(user);

        log.info("User deleted successfully: {}", id);
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
        commonResponse.setMessage("user Deleted Successfully");

        return ResponseEntity.ok(commonResponse);
    }


    @Override
    public BaseResponse<PageResponse<List<GetUserDto>, CountDto>> getAllUser(Integer pageNumber, Integer pageSize, String search) {

        log.info("Fetching all active users");
        Pageable pageable = PageRequest.of(pageNumber+1,pageSize, Sort.by("id").ascending());

        Page<Users> usersPage;

        if (search != null && !search.trim().isEmpty()) {

            usersPage = usersRepository.searchUser(search,pageable);
        }
        else{
            usersPage = usersRepository.findAllByIsActiveTrue(pageable);
        }

        List<GetUserDto> getUserDtoList = new ArrayList<>();
        if (!usersPage.getContent().isEmpty()) {
            for (Users user : usersPage.getContent()) {
                if (user.getIsDeleted() == Boolean.FALSE) {
                    GetUserDto getUserDto = new GetUserDto();

                    getUserDto.setId(user.getId());
                    getUserDto.setEmail(user.getEmail());
                    getUserDto.setLastName(user.getLastName());
                    getUserDto.setFirstName(user.getFirstName());
                    getUserDto.setPhoneNumber(user.getPhoneNumber());
                    getUserDto.setSsoProvider(user.getSsoProvider());
                    getUserDto.setSsoProviderSubject(user.getSsoProviderSubject());
                    getUserDto.setProfileImageUrl(user.getProfileImageUrl());
                    getUserDto.setIsActive(user.getIsActive());
                    getUserDto.setIsEmailVerified(user.getIsEmailVerified());
                    getUserDto.setIsPhoneVerified(user.getIsPhoneVerified());
                    getUserDto.setLastLoginAt(user.getLastLoginAt());
                    getUserDto.setLastLoginIp(user.getLastLoginIp());
                    getUserDto.setTwoFactorEnabled(user.getTwoFactorEnabled());
                    getUserDto.setFailedLoginAttempts(user.getFailedLoginAttempts());
                    getUserDto.setAccountLockedUntil(user.getAccountLockedUntil());
                    getUserDto.setCreatedAt(user.getCreatedAt());
                    getUserDto.setUpdatedAt(user.getUpdatedAt());
                    getUserDto.setCreatedBy(user.getCreatedBy());
                    getUserDto.setUpdatedBy(user.getUpdatedBy());
                    getUserDto.setIsDeleted(false);

                    log.info("Total users returned: {}", getUserDtoList.size());
                    getUserDtoList.add(getUserDto);
                }
            }
        }

        PageResponse<List<GetUserDto>,CountDto> pageResponse = new PageResponse<>();

        pageResponse.setData(getUserDtoList);
        pageResponse.setPage(usersPage.getNumber()+1);
        pageResponse.setTotalElements( usersPage.getTotalElements());
        pageResponse.setTotalPages(usersPage.getTotalPages());
        pageResponse.setHasNext(usersPage.hasNext());
        pageResponse.setHasPrevious(usersPage.hasPrevious());

        log.info("Fetching  List of users  successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, pageResponse);
    }

    @Override
    public BaseResponse<List<RoleDto>> roleList() {


        List<Roles> rolesList = rolesRepository.findAll();
        List<RoleDto> roleDtoList = new ArrayList<>();

        for (Roles role : rolesList) {
            RoleDto dto = new RoleDto();
            dto.setId(role.getId());
            dto.setRoleName(role.getRoleName());
            roleDtoList.add(dto);
        }

          return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,roleDtoList);

    }

    @Override
    public BaseResponse<List<ClientListDto>> clientList() {

        List<Client> clientDtoList = clientRepository.findAll();

          List<ClientListDto> clientList = new ArrayList<>();

        for(Client client: clientDtoList){
            ClientListDto clientListDto1 = new ClientListDto();
            clientListDto1.setId(client.getId());
            clientListDto1.setClientName(client.getClientName());
            clientList.add(clientListDto1);
        }
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,clientList);
    }


    @Override
    public BaseResponse<List<TenantListDto>> tenantList() {

        List<Tenants> tenantsList = tenantsRepository.findAll();
        List<TenantListDto> tenantListDtoList = new ArrayList<>();

        for(Tenants tenants : tenantsList){
            TenantListDto tenantListDto = new TenantListDto();
            tenantListDto.setId(tenants.getId());
            tenantListDto.setTenantName(tenants.getTenantName());

            ClientListDto clientListDto=new ClientListDto();
            clientListDto.setId(tenants.getClient().getId());
            clientListDto.setClientName(tenants.getClient().getClientName());

            tenantListDto.setClient(clientListDto);
            tenantListDtoList.add(tenantListDto);
        }

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,tenantListDtoList);
    }


    @Override
    public BaseResponse<DashboardCountDto> getDashboardCounts() {


        Object[] result = (Object[]) userRoleRepository.getDashboardCounts();

         DashboardCountDto dashboardCountDto = new DashboardCountDto();

        dashboardCountDto.setClientCount((Long) result[0]);
        dashboardCountDto.setTotalTenantCount((Long) result[1]);
        dashboardCountDto.setStaffCount((Long) result[2]);
        dashboardCountDto.setSuspendedCount((Long) result[3]);

        dashboardCountDto.setActiveClient((Long) result[4]);
        dashboardCountDto.setInactiveClient((Long) result[5]);
        dashboardCountDto.setSuspendedClient((Long) result[6]);

        dashboardCountDto.setActiveTenant((Long) result[7]);
        dashboardCountDto.setInActiveTenant((Long) result[8]);
        dashboardCountDto.setSuspendedTenant((Long) result[9]);

        dashboardCountDto.setActiveStaff((Long) result[10]);
        dashboardCountDto.setInActiveStaff((Long) result[11]);
        dashboardCountDto.setSuspendedStaff((Long) result[12]);


        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,dashboardCountDto);
    }

























    @Override
    public BaseResponse<String> customerSignUp(CustomerSignUpDto customerSignUpDto) {

        log.info("started");
        Map<String,Object> payload  = new HashMap<>();
        payload.put("id",customerSignUpDto.getId());
        payload.put("email",customerSignUpDto.getEmail());
        payload.put("phoneNumber",customerSignUpDto.getPhoneNumber());


        EventMessage eventMessage = new EventMessage();
        eventMessage.setEventType("CUSTOMER_SIGNED_UP");
        eventMessage.setAggregateId(customerSignUpDto.getId().toString());
        eventMessage.setPayload(payload);


          log.info("publish method entering ");
         producer.publish(eventMessage);

         log.info("Returning response");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,"event sent");
    }

    @Override
    public BaseResponse<String> sendHi() {

        log.info("sendHi started");

        Map<String, Object> payload = new HashMap<>();
        payload.put("message", "hi");

        EventMessage eventMessage = new EventMessage();
        eventMessage.setEventType("SEND_HI");
        eventMessage.setAggregateId("HI");
        eventMessage.setPayload(payload);

        log.info("Publishing SEND_HI event");
        producer.publish(eventMessage);

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,"message  sent ");
    }

    @Override
    public BaseResponse<String> sendHello() {

        log.info("sendHello started");

        Map<String, Object> payload = new HashMap<>();
        payload.put("message", "hello");

        EventMessage eventMessage = new EventMessage();
        eventMessage.setEventType("SEND_HELLO");
        eventMessage.setAggregateId("HELLO");
        eventMessage.setPayload(payload);

        log.info("Publishing SEND_HELLO event");
        producer.publish(eventMessage);

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,"message  sent ");
    }


}

