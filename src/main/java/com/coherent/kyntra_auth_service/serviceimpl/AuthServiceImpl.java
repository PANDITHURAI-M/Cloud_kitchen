package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.exception.InvalidOtpException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.model.*;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.enums.AuthResponseType;
import com.coherent.kyntra_auth_service.enums.SsoProvider;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.LoginResponse;
import com.coherent.kyntra_auth_service.util.JwtUtil;
import com.coherent.kyntra_auth_service.response.TokenResponse;
import com.coherent.kyntra_auth_service.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.coherent.kyntra_auth_service.util.Status;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserRoleRepository userRoleRepository;
    private final ClientRepository clientRepository;
    private final RolesRepository rolesRepository;
    private final ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository;
    private final ModulesServiceImpl modulesService;
    private final RolePermissionServiceImpl permissionService;
    private final SubscriptionModuleMappingRepository subscriptionModuleMappingRepository;
    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final SubscriptionPlanServiceImpl subscriptionPlanServiceImpl;
    private final ModulesRepository modulesRepository;
    private final JavaMailSender javaMailSender;
    public AuthServiceImpl(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, UserRoleRepository userRoleRepository, ClientRepository clientRepository,
                           RolesRepository rolesRepository, ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository,
                           ModulesServiceImpl modulesService, RolePermissionServiceImpl permissionService, SubscriptionModuleMappingRepository subscriptionModuleMappingRepository,
                           SubscriptionPlanRepository subscriptionPlanRepository, SubscriptionPlanServiceImpl subscriptionPlanServiceImpl, ModulesRepository modulesRepository, JavaMailSender javaMailSender) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.userRoleRepository = userRoleRepository;
        this.clientRepository = clientRepository;
        this.rolesRepository = rolesRepository;
        this.clientSubscriptionPlanMappingRepository = clientSubscriptionPlanMappingRepository;
        this.modulesService = modulesService;
        this.permissionService = permissionService;
        this.subscriptionModuleMappingRepository = subscriptionModuleMappingRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.subscriptionPlanServiceImpl = subscriptionPlanServiceImpl;
        this.modulesRepository = modulesRepository;
        this.javaMailSender = javaMailSender;
    }
    public String generateOtp() {
        return String.valueOf(100000 + new SecureRandom().nextInt(900000));
    }
    private final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Override
    public LoginResponse login(LoginDto loginDto, HttpServletRequest request, HttpServletResponse response) {


        log.info("Login attempt for email: {}", loginDto.getEmail());

        LoginResponse loginResponse = new LoginResponse();

        Users users = usersRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> {
                    log.warn("Login failed: Email not found -> {}", loginDto.getEmail());
                    return new CustomException("Invalid email or password");
                });

        if (!passwordEncoder.matches(loginDto.getPassword(), users.getPasswordHash())) {

            log.warn("Login failed: Wrong password for email {}", loginDto.getEmail());
            throw new CustomException("Invalid email or password");
        }

        log.info("User authenticated successfully: userId={}", users.getId());

        users.setLastLoginAt(LocalDateTime.now());
        usersRepository.save(users);
        log.info("Updated last login time for userId={}", users.getId());


        TokenResponse token = jwtUtil.generateToken(users);
        log.info("Generated access & refresh tokens for userId={}", users.getId());

        loginResponse.setStatus(AuthResponseType.SUCCESS);
        loginResponse.setMessage(AuthResponseType.SUCCESS.getMessage());

        LoginUserResponseDto loginUserResponseDto = new LoginUserResponseDto();
        loginUserResponseDto.setId(users.getId());
        loginUserResponseDto.setName(users.getFirstName());
        loginUserResponseDto.setEmail(users.getEmail());

        List<UserRole> userRoles = userRoleRepository.findUserWithRoles(users.getId());
        List<UserRoleResponseDto> userRoleResponseDtoList = new ArrayList<>();
        Long clientId = null;
        for (UserRole userRole1 : userRoles) {
            UserRoleResponseDto userRoleResponseDto = new UserRoleResponseDto();
            userRoleResponseDto.setRoleName(userRole1.getRole().getRoleName());
            if(userRole1.getTenant()!=null) {
                userRoleResponseDto.setTenantId(userRole1.getTenant().getId());
            }else{
                userRoleResponseDto.setTenantId(null);
            }
            userRoleResponseDto.setClientId(userRole1.getClient().getId());
            clientId=userRole1.getClient().getId();

            List<PermissionResponseDto> permissionResponseDtoList = userRoleRepository.findPermissionsByRoleIds(userRoles.stream()
                            .map(m->m.getRole().getId()).toList())
                    .stream()
                    .map(permissionService::extractPermissionResponseDto).toList();

            userRoleResponseDto.setPermissions(permissionResponseDtoList);
            userRoleResponseDtoList.add(userRoleResponseDto);
        }

        if (clientId==null){
            throw new NullPointerException("Client Id is not found for the user");
        }
        ClientSubscriptionPlanMapping clientSubscriptionPlanMapping = clientSubscriptionPlanMappingRepository.findByClientId_Id(clientId).orElseThrow(()->new NotFoundException("Client Subscription Not Found"));
        SubscriptionPlans subscriptionPlans = subscriptionPlanRepository.findByIdAndIsDeletedFalse(clientSubscriptionPlanMapping.getSubscriptionPlanId().getId()).orElseThrow(
                ()-> new NotFoundException("Subscription Plan Not found"));
        loginUserResponseDto.setSubscriptionPlansDto(subscriptionPlanServiceImpl.extractSubscriptionPlanDto(subscriptionPlans));

        List<SubscriptionModuleMapping>    dbSubscriptionModuleList = subscriptionModuleMappingRepository.findBySubscriptionPlanIdAndIsDeletedFalse(clientSubscriptionPlanMapping.getSubscriptionPlanId().getId());
        List<Long> moduleIds = dbSubscriptionModuleList.stream()
                .map(sm -> sm.getModuleId().getId())
                .toList();

        List<ModulesDto> modules = modulesRepository.findAllById(moduleIds).stream().map(modulesService::extractModulesDto).toList();
        loginUserResponseDto.setModulesDto(modules);

        loginUserResponseDto.setRoles(userRoleResponseDtoList);
        loginResponse.setUser(loginUserResponseDto);

        TokenResponse tokenResponse = new TokenResponse();
        tokenResponse.setAccessToken(token.getAccessToken());
        tokenResponse.setRefreshToken(token.getRefreshToken());
        tokenResponse.setExpiresIn(CommonConstants.EXPIRY_TIME);

        loginResponse.setTokenResponse(tokenResponse);

        log.info("Login successful for userId={} email={}", users.getId(), users.getEmail());

        return loginResponse;
    }


    @Override
    @Transactional
    public BaseResponse<String> clientSignUp(ClientSignUpDto clientSignUpDto) {

        log.info("client signUp started");
        Client client = new Client();

        client.setClientName(clientSignUpDto.getClientName());
        client.setEmail(clientSignUpDto.getEmail());
        client.setPhoneNumber(clientSignUpDto.getPhoneNumber());
        client.setAddress(clientSignUpDto.getAddress());
        client.setCity(clientSignUpDto.getCity());
        client.setPostalCode(clientSignUpDto.getPostalCode());
        client.setBusinessRegistrationNumber(clientSignUpDto.getBusinessRegistrationNumber());
        client.setIsDeleted(Boolean.FALSE);
        client.setCreatedAt(LocalDateTime.now());
        client.setUpdatedAt(LocalDateTime.now());
        client.setOnBoardingCompleted(Boolean.FALSE);
        client.setStatus(Status.ACTIVE);
        client.setCountry("India");

        Long id = UserContextHolder.getUserDto().getId();
        client.setCreatedBy(id);
        client.setUpdatedBy(id);

        clientRepository.save(client);
        log.info("client saved");

        Users user = new Users();
        ClientUserDto clientUserDto = clientSignUpDto.getClientUserDto();
        user.setEmail(clientUserDto.getEmail());
        user.setPasswordHash(passwordEncoder.encode(clientUserDto.getPasswordHash()));

        String[] nameParts = splitFullName(clientSignUpDto.getClientName());
        user.setFirstName(nameParts[0]);
        user.setLastName(nameParts[1]);

        user.setSsoProvider(SsoProvider.valueOf(clientUserDto.getSsoProvider()));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setPhoneNumber(clientSignUpDto.getPhoneNumber());
        user.setCreatedBy(id);
        user.setUpdatedBy(id);
        user.setIsActive(Boolean.TRUE);
        user.setIsDeleted(Boolean.FALSE);

        usersRepository.save(user);
        log.info("user saved");

        UserRole userRole = new UserRole();
        userRole.setClient(client);
        userRole.setUser(user);
        userRole.setTenant(null);

        Roles roles = rolesRepository.findByRoleCode(CommonConstants.CLIENT_CODE)
                .orElseThrow(() -> new CustomException(CommonConstants.ROLE_NOT_FOUND));

        userRole.setRole(roles);
        userRole.setCreatedBy(user.getId());
        userRole.setUpdatedBy(user.getId());
        userRole.setCreatedAt(LocalDateTime.now());
        userRole.setUpdatedAt(LocalDateTime.now());
        userRole.setUpdatedBy(id);
        userRole.setCreatedBy(id);

        userRoleRepository.save(userRole);
        log.info("userRole saved");

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, CommonConstants.SIGNUP_SUCCESS);
    }


    @Override
    public ResponseEntity<@NonNull CommonResponse> changePassword(ChangePasswordDto changePasswordDto) {

        Optional<Users> users=usersRepository.findByEmail(changePasswordDto.getEmail());
        if(users.isEmpty()){
            throw new NullCheckException("email not exists");
        }

        Users users1=users.get();
        if(!passwordEncoder.matches(changePasswordDto.getOldPassword(),users1.getPasswordHash())){
            throw new CustomException("old password is incorrect");

        }

        if(passwordEncoder.matches(changePasswordDto.getNewPassword(),users1.getPasswordHash())){
            throw new CustomException("new password should not be like old password");

        }

        users1.setPasswordHash(passwordEncoder.encode(changePasswordDto.getNewPassword()));
        users1.setUpdatedAt(LocalDateTime.now());
        usersRepository.save(users1);

      CommonResponse commonResponse=new CommonResponse();
      commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
      commonResponse.setMessage(CommonConstants.SUCCESS);

        return ResponseEntity.ok(commonResponse);


    }

    @Override
    public ResponseEntity<@NonNull CommonResponse> otpSend(LoginDto loginDto) {
        String otp = generateOtp();
        Optional<Users> users = usersRepository.findByEmail(loginDto.getEmail());

        if (users.isEmpty()) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(loginDto.getEmail());
            message.setSubject("Invalid Email");
            message.setText("your email is not register please register");
            javaMailSender.send(message);

            throw new NotFoundException("invalid email");
        }
        Users users1=users.get();
        users1.setOtp(otp);
        users1.setOtpVerified(false);
        users1.setUpdatedAt(LocalDateTime.now());
        users1.setExpiryTime(LocalDateTime.now().plusMinutes(2));
        usersRepository.save(users1);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(users1.getEmail());
        message.setSubject("YOUR PASSWORD RESET OTP");
        message.setText("YOUR OTP FOR RESET PASSWORD IS " + otp);
        javaMailSender.send(message);

        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage(CommonConstants.SUCCESS);
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);

        return ResponseEntity.ok(commonResponse);


    }

    @Override
    public ResponseEntity<@NonNull CommonResponse> otpVerify(OtpVerifiedDto otpVerifiedDto) {
        Optional<Users> users = usersRepository.findByEmail(otpVerifiedDto.getEmail());
        if(users.isEmpty()){
            throw new NotFoundException("Invalid email");
        }

        Users users1=users.get();
        if(users1.getOtp()==null || !users1.getOtp().equals(otpVerifiedDto.getOtp())){
            throw new InvalidOtpException("Invalid otp");
        }
        if (users1.getExpiryTime() == null || users1.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new InvalidOtpException("OTP expired");
        }

        users1.setOtp(null);
        users1.setExpiryTime(null);
        users1.setOtpVerified(true);
        usersRepository.save(users1);

        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
        commonResponse.setMessage(CommonConstants.SUCCESS);

        return ResponseEntity.ok(commonResponse);
    }

    @Override
    public ResponseEntity<@NonNull CommonResponse> passwordUpdate(UpdatePasswordDto updatePasswordDto) {
        Optional<Users> users = usersRepository.findByEmail(updatePasswordDto.getEmail());
        if(users.isEmpty()){
            throw new NotFoundException("Invalid email");
        }

        Users users1=users.get();
        if(users1.getOtpVerified()==null || !users1.getOtpVerified()){
            throw new CustomException("please verify the otp");
        }


        users1.setPasswordHash(passwordEncoder.encode(updatePasswordDto.getNewPassword()));
        users1.setOtpVerified(true);
        users1.setUpdatedAt(LocalDateTime.now());
        usersRepository.save(users1);


        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage(CommonConstants.SUCCESS);
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);

        return ResponseEntity.ok(commonResponse);
    }

    private String[] splitFullName(String fullName) {

        String firstName = null;
        String lastName = null;

        if (fullName != null && !fullName.trim().isEmpty()) {
            String[] parts = fullName.trim().split("\\s+");

            firstName = parts[0];
            if (parts.length > 1) {
                lastName = String.join(" ", Arrays.copyOfRange(parts, 1, parts.length));
            }
        }
        return new String[]{firstName, lastName};
    }
}
