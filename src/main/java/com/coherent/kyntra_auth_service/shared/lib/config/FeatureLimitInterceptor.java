package com.coherent.kyntra_auth_service.shared.lib.config;


import com.coherent.kyntra_auth_service.config.CacheLoader;
import com.coherent.kyntra_auth_service.config.JwtFilter;
import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.UserDto;
import com.coherent.kyntra_auth_service.exception.AccessDeniedException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.model.RolePermissions;
import com.coherent.kyntra_auth_service.model.Tenants;
import com.coherent.kyntra_auth_service.model.UserRole;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.service.FeatureLimitService;
import com.coherent.kyntra_auth_service.service.FeaturePolicyRegistry;
import com.coherent.kyntra_auth_service.shared.lib.dto.APIPermissionDTO;
import com.coherent.kyntra_auth_service.shared.lib.dto.SubscriptionFeatureLimitDTO;
import com.coherent.kyntra_auth_service.util.JwtUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Getter
@Setter
public class FeatureLimitInterceptor implements HandlerInterceptor{

    private final Logger log = LoggerFactory.getLogger(FeatureLimitInterceptor.class);
    private final FeatureLimitService featureLimitService;

    private final FeaturePolicyRegistry featurePolicyRegistry;

    private FeaturePolicyHandler featurePolicyHandler;

    private final ApiMasterRepository apiMasterRepository;

    private final RolesRepository rolesRepository;

    private final UserRoleRepository userRoleRepository;

    private final RolePermissionsRepository rolePermissionsRepository;

    private final TenantsRepository tenantsRepository;

    private final CacheLoader cacheLoader;

    private final SubscriptionFeatureMappingRepository subscriptionFeatureMappingRepository;

    private final ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository;

    private final ApiFeatureMappingRepository apiFeatureMappingRepository;

    private final FeatureFlagRepository featureFlagRepository;

    private final JwtFilter jwtFilter;

    private final JwtUtil jwtUtil;
    public FeatureLimitInterceptor(FeatureLimitService featureLimitService, FeaturePolicyRegistry featurePolicyRegistry, ApiMasterRepository apiMasterRepository, RolesRepository rolesRepository, UserRoleRepository userRoleRepository, RolePermissionsRepository rolePermissionsRepository, TenantsRepository tenantsRepository, CacheLoader cacheLoader, SubscriptionFeatureMappingRepository subscriptionFeatureMappingRepository, ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository, ApiFeatureMappingRepository apiFeatureMappingRepository, FeatureFlagRepository featureFlagRepository, JwtFilter jwtFilter, JwtUtil jwtUtil) {
        this.featureLimitService = featureLimitService;
        this.featurePolicyRegistry = featurePolicyRegistry;
        this.apiMasterRepository = apiMasterRepository;
        this.rolesRepository = rolesRepository;
        this.userRoleRepository = userRoleRepository;
        this.rolePermissionsRepository = rolePermissionsRepository;
        this.tenantsRepository = tenantsRepository;
        this.cacheLoader = cacheLoader;
        this.subscriptionFeatureMappingRepository = subscriptionFeatureMappingRepository;
        this.clientSubscriptionPlanMappingRepository = clientSubscriptionPlanMappingRepository;
        this.apiFeatureMappingRepository = apiFeatureMappingRepository;
        this.featureFlagRepository = featureFlagRepository;
        this.jwtFilter = jwtFilter;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,@NonNull Object handler) throws Exception {
        String jwtToken = jwtFilter.extractJwtToken(request.getHeader("Authorization"));

        if (jwtToken == null) {
            log.info("JWT token missing");
            throw new ServletException("JWT token is null ");
        }
        Claims claims = jwtUtil.parseToken(jwtToken);

        UserDto user = UserContextHolder.getUserDto();
        Long userId = user.getId();
        if(userId==null){
            userId = claims.get("id", Long.class);
        }
         Optional<UserRole> userRole = userRoleRepository.findByUserId(userId).stream().findFirst();
         if(userRole.isPresent()){
            long dbRoleId =  userRole.get().getRole().getId();
            //Skipping for super admin
            if(dbRoleId==1){
                return true;
            }
         }

        List<APIPermissionDTO> apiPermission = cacheLoader.getListFromRedis(CommonConstants.API_MASTERS, new TypeReference<>() {
        });
        List<SubscriptionFeatureLimitDTO> featureLimit = cacheLoader.getListFromRedis(CommonConstants.CLIENT_FEATURE_SUBSCRIPTIONS, new TypeReference<>() {
        });
        Set<Long> apiPermissionIds = apiPermission.stream()
                .map(APIPermissionDTO::getFeatureFlagId)
                .collect(Collectors.toSet());

        if(request.getRequestURI().contains(CommonConstants.LOGIN_API)|| request.getRequestURI().contains(CommonConstants.CLIENT_SIGNUP)){
            return true;
        }
        log.info(CommonConstants.INTERCEPTOR_PRE_HANDLE_STARTED);
        // Client Header
        String clientIdHeader= request.getHeader(CommonConstants.CLIENT_ID_HEADER);
        // tenant Header
        String tenantIdHeader = request.getHeader(CommonConstants.TENANT_ID_HEADER);

        if(clientIdHeader==null){
            sendError(response, CommonConstants.CLIENT_ID+CommonConstants.MISSING_IN_HEADER);
            return false;
        }

        if (tenantIdHeader==null){
            sendError(response, CommonConstants.TENANT_ID+CommonConstants.MISSING_IN_HEADER);
            return false;
        }
        long clientId = Long.parseLong(clientIdHeader);
        long tenantId = Long.parseLong(tenantIdHeader);
        UserDto userDto = UserContextHolder.getUserDto();
        userDto.setClientId(clientId);
        userDto.setTenantId(tenantId);
        String apiPath = request.getRequestURI();
        String httpMethod = request.getMethod();

        // Checking For Api Path and Method
        // - 1 -
        log.info("Api Master Checking...");
        long apiPermissionId = apiPermission.stream().filter(a -> a.getApiPath().equalsIgnoreCase(apiPath) && a.getMethod().equalsIgnoreCase(httpMethod)).map(APIPermissionDTO::getPermissionId).findFirst().orElse(0L);


        //Finding Tenant for Client id
        log.info("Tenants Checking...");
        Tenants dbTenants = tenantsRepository.findById(tenantId).orElseThrow(()-> {
                    log.info(CommonConstants.TENANT+CommonConstants.NOT_FOUND);
                    return new NotFoundException(CommonConstants.TENANT+CommonConstants.NOT_FOUND);
                }
        );
        Long dbClientId = dbTenants.getClient().getId();

        // -- 2 --
        //Getting User Roles From User id or Client id or Tenant id
        log.info("User Roles Checking...");

        UserRole dbUserRole = userRoleRepository.findByUserIdAndTenantIdAndClientId(userId,clientId,tenantId)
                .orElseThrow(()->new NotFoundException(CommonConstants.USER_ROLE+CommonConstants.NOT_FOUND));

        //Getting Roles Permission From Client id or Tenant id
        log.info("Roles Permission Checking...");
        RolePermissions dbRolePermissions = rolePermissionsRepository.findByRoleIdAndPermissionId(dbUserRole.getRole().getId(), apiPermissionId)
                .orElseThrow(()->new NotFoundException(CommonConstants.ROLE_PERMISSION+CommonConstants.NOT_FOUND+CommonConstants.ROLE_ID +dbUserRole.getRole().getId()+CommonConstants.PERMISSIONS_ID+apiPermissionId));

        long tenantPermissionId = dbRolePermissions.getPermissions().getId();

        // Checking for Api Access
        if(tenantPermissionId!=apiPermissionId){
            throw new AccessDeniedException(CommonConstants.USER+CommonConstants.CANNOT_ACCESS_THIS_API);
        }
        //Checking Client Subscription Plan
        log.info(CommonConstants.CLIENT_SUBSCRIPTION+ CommonConstants.CHECKING);
        String limitValue = featureLimit.stream().filter(a -> a.getClientId()==(clientId) && apiPermissionIds.contains(a.getFeatureFlagId())).map(SubscriptionFeatureLimitDTO::getFeatureLimitValue).findFirst().orElse("");
        log.info("Subscription Feature Mapping checking...");
        long featureFlagId = apiPermission.stream().filter(a -> a.getApiPath().equalsIgnoreCase(apiPath) && a.getMethod().equalsIgnoreCase(httpMethod)).map(APIPermissionDTO::getFeatureFlagId).findFirst().orElse(0L);
        userDto.setFeatureFlagId(featureFlagId);

        log.info("Feature Flag checking...");
        FeatureFlags dbFeatureFlags = featureFlagRepository.findById(featureFlagId).orElseThrow(()->new NotFoundException("Feature Flag not found "));

        FeatureContext featureContext= new FeatureContext();
        featureContext.setFeatureId(featureFlagId);
        featureContext.setRequest(request);
        featureContext.setResponse(response);
        featureContext.setFeatureDataType(dbFeatureFlags.getFeatureDataType().toString() );
        featureContext.setClientId(dbClientId);
        featureContext.setLimitValue(limitValue);
        featurePolicyHandler = featurePolicyRegistry.getHandler(dbFeatureFlags.getFeatureKey());

        if(!featurePolicyHandler.supports(dbFeatureFlags.getFeatureKey())){
            sendError(response, CommonConstants.FEATURE_CODE_DOES_NOT_SUPPORT);
            return false;
        }

        log.info("FeaturePolicyHandler Validation in Interceptor");
        featurePolicyHandler.validate(featureContext);

        log.info(CommonConstants.INTERCEPTOR_PRE_HANDLE_ENDED);
        return true;
    }

    @Override
    public void postHandle(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NonNull Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NonNull Object handler,  Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }

    private void sendError(HttpServletResponse response, String message) throws IOException {
        response.setStatus(CommonConstants.STATUS_NOT_FOUND);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"" + message + "\"}");
    }

}
