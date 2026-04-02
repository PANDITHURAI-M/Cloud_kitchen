package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.enums.FoodType;
import com.coherent.kyntra_auth_service.enums.OutletType;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.model.*;
import com.coherent.kyntra_auth_service.repository.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.TenantService;
import com.coherent.kyntra_auth_service.util.Status;
import jakarta.transaction.Transactional;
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


@Service
public class  TenantServiceImpl implements TenantService {

    private final ClientRepository clientRepository;
    private final TenantsRepository tenantsRepository;
    private final UsersRepository usersRepository;
    private final TenantSetupRepository tenantSetupRepository;
    private final ClientFeatureUsageRepository clientFeatureUsageRepository;
    private static final Logger log = LoggerFactory.getLogger(TenantServiceImpl.class);

    public TenantServiceImpl(ClientRepository clientRepository, TenantsRepository tenantsRepository, UsersRepository usersRepository, TenantSetupRepository tenantSetupRepository, ClientFeatureUsageRepository clientFeatureUsageRepository) {
        this.clientRepository = clientRepository;
        this.tenantsRepository = tenantsRepository;
        this.usersRepository = usersRepository;
        this.tenantSetupRepository = tenantSetupRepository;
        this.clientFeatureUsageRepository = clientFeatureUsageRepository;
    }


    @Override
    @Transactional
    public ResponseEntity<CommonResponse> createTenant(TenantsDto tenantsDto) {

        log.info(" started creating tenant");

        Long userid = UserContextHolder.getUserDto().getId();
        Users users = usersRepository.findById(userid)
                .orElseThrow(() -> new CustomException(" user id is not found "));


        if (tenantsRepository.existsByEmail(tenantsDto.getEmail())) {
            log.error("email is already exists");
            throw new CustomException("Email already exists");
        }

        Client client = clientRepository.findById(tenantsDto.getClientId())
                .orElseThrow(() -> {
                    log.error("client id is null");
                    return new NotFoundException("client id is noT Found");
                });


        Tenants tenants = new Tenants();
        tenants.setTenantName(tenantsDto.getTenantName());

        tenants.setEmail(tenantsDto.getEmail());
        tenants.setClient(client);
        tenants.setTenantCode(tenantsDto.getTenantCode());
        tenants.setOutletType(OutletType.valueOf(tenantsDto.getOutletType()));

        tenants.setPhoneNumber(tenantsDto.getPhoneNumber());
        tenants.setAlternatePhoneNumber(tenants.getPhoneNumber());
        tenants.setAddressLine(tenantsDto.getAddressLine());
        tenants.setCity(tenantsDto.getCity());
        tenants.setState(tenantsDto.getState());
        tenants.setCountry(tenantsDto.getCountry());
        tenants.setPostalCode(tenantsDto.getPostalCode());
        tenants.setLatitude(tenantsDto.getLatitude());
        tenants.setLongitude(tenantsDto.getLongitude());
        tenants.setFssaiNo(tenantsDto.getFssaiNo());
        tenants.setGstNumber(tenantsDto.getGstNumber());

        tenants.setOperatingHours(tenantsDto.getOperatingHours());
        tenants.setFoodType(FoodType.valueOf(tenantsDto.getFoodType()));
        tenants.setStatus(Status.valueOf(tenantsDto.getStatus()));
        tenants.setIsDeliveryEnabled(Boolean.TRUE);
        tenants.setIsTakeawayEnabled(Boolean.TRUE);
        tenants.setCreatedAt(LocalDateTime.now());
        tenants.setUpdatedAt(LocalDateTime.now());

        tenants.setCreatedBy(users);
        tenants.setUpdatedBy(users);
        tenants.setIsActive(Boolean.TRUE);

        log.info("creating and setting  tenant_setup into tenants");

        List<TenantSetup> tenantSetupList = new ArrayList<>();
        if (tenantsDto.getTenantSetupDtoList() != null) {
            List<TenantSetupDto> tenantSetupDtoList = tenantsDto.getTenantSetupDtoList();
            for (TenantSetupDto tenantSetupDto : tenantSetupDtoList) {

                TenantSetup tenantSetup = new TenantSetup();
                tenantSetup.setSetupCode(tenantSetupDto.getSetupCode());
                tenantSetup.setSetupDescription(tenantSetupDto.getSetupDescription());
                tenantSetup.setValue(tenantSetupDto.getValue());
                tenantSetup.setIsActive(Boolean.TRUE);
                tenantSetup.setTenant(tenants);

                tenantSetupList.add(tenantSetup);
            }
            tenants.setTenantSetupList(tenantSetupList);
        }

        tenantsRepository.save(tenants);
        UserDto userDto = UserContextHolder.getUserDto();
        ClientFeatureUsage clientFeatureUsage = clientFeatureUsageRepository.findByClientIdAndFeatureId(userDto.getClientId(),userDto.getFeatureFlagId()).orElseThrow(
                ()-> new CustomException("No Feature Usage found for client id : "+userDto.getClientId()+" and feature id : "+userDto.getFeatureFlagId())
        );
        clientFeatureUsage.setUsageCount(clientFeatureUsage.getUsageCount()+CommonConstants.ONE);
        clientFeatureUsageRepository.save(clientFeatureUsage);

        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("tenant  and tenant_setup saved successfully");

        log.info("successfully created tenant and tenant setup ");
        return ResponseEntity.ok(response);
    }

    @Override
    @Transactional
    public ResponseEntity<CommonResponse> updateTenant(UpdateTenantDto updateTenantDto) {


        log.info("start updating tenant ");

        Tenants tenants = tenantsRepository.findByIdAndIsActiveTrue(updateTenantDto.getId())
                .orElseThrow(() -> {
                    log.error("tenant not found with id {}", updateTenantDto.getId());
                    return new UserNotFoundException("tenant not Found " + updateTenantDto.getId());
                });

        tenants.setTenantName(updateTenantDto.getTenantName());
        tenants.setTenantCode(updateTenantDto.getTenantCode());

        Client client = clientRepository.findById(updateTenantDto.getClientId())
                .orElseThrow(() -> new NotFoundException("client Id is ont found "));

        tenants.setClient(client);

        tenants.setOutletType(OutletType.valueOf(updateTenantDto.getOutletType()));
        tenants.setEmail(updateTenantDto.getEmail());
        tenants.setPhoneNumber(updateTenantDto.getPhoneNumber());
        tenants.setAddressLine(updateTenantDto.getAddressLine());
        tenants.setCity(updateTenantDto.getCity());
        tenants.setStatus(Status.valueOf(updateTenantDto.getStatus()));
        tenants.setFoodType(FoodType.valueOf(updateTenantDto.getFoodType()));
        tenants.setAlternatePhoneNumber(updateTenantDto.getAlternatePhoneNumber());
        tenants.setState(updateTenantDto.getState());
        tenants.setCountry(updateTenantDto.getCountry());
        tenants.setPostalCode(updateTenantDto.getPostalCode());
        tenants.setLatitude(updateTenantDto.getLatitude());
        tenants.setLongitude(updateTenantDto.getLongitude());
        tenants.setFssaiNo(updateTenantDto.getFssaiNo());
        tenants.setGstNumber(updateTenantDto.getGstNumber());
        tenants.setOperatingHours(updateTenantDto.getOperatingHours());
        tenants.setUpdatedAt(LocalDateTime.now());

        Long id = UserContextHolder.getUserDto().getId();
        Users users = usersRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new CustomException(" user id is not found "));

        tenants.setUpdatedBy(users);


        if (updateTenantDto.getTenantSetupDtoList() != null) {

            List<TenantSetup> tenantSetupListExists = tenants.getTenantSetupList();
            for (TenantSetup exists : tenantSetupListExists) {

                List<TenantSetup> tenantSetups = tenantSetupRepository.findTenantAndSetup(exists.getTenant().getId());
                for (TenantSetup tenantSetup : tenantSetups) {
                    tenantSetupRepository.deleteById(tenantSetup.getId());
                }

            }
        }

        List<TenantSetup> tenantSetupList = new ArrayList<>();
        if (updateTenantDto.getTenantSetupDtoList() != null) {
            List<TenantSetupDto> tenantSetupDtoList = updateTenantDto.getTenantSetupDtoList();
            for (TenantSetupDto tenantSetupDto : tenantSetupDtoList) {

                TenantSetup tenantSetup = new TenantSetup();
                tenantSetup.setSetupCode(tenantSetupDto.getSetupCode());
                tenantSetup.setSetupDescription(tenantSetupDto.getSetupDescription());
                tenantSetup.setValue(tenantSetupDto.getValue());
                tenantSetup.setIsActive(Boolean.TRUE);
                tenantSetup.setTenant(tenants);

                tenantSetupList.add(tenantSetup);
            }
            tenants.setTenantSetupList(tenantSetupList);
        }

        tenantsRepository.save(tenants);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS);
        response.setMessage("tenant updated successfully");

        log.info("successfully updated tenant ");

        return ResponseEntity.ok(response);
    }

    @Override
    public BaseResponse<GetTenantDto> getTenants(Long id) {

        log.info("fetching tenant by id ");
        Tenants tenant = tenantsRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("tenant id not Found"));

        GetTenantDto getTenantDto = new GetTenantDto();

        getTenantDto.setId(tenant.getId());
        getTenantDto.setTenantName(tenant.getTenantName());
        getTenantDto.setTenantCode(tenant.getTenantCode());
        getTenantDto.setClientId(tenant.getClient().getId());
        getTenantDto.setOutletType(tenant.getOutletType().getValue());
        getTenantDto.setStatus(tenant.getStatus().name());
        getTenantDto.setFoodType(tenant.getFoodType().name());
        getTenantDto.setPhoneNumber(tenant.getPhoneNumber());
        getTenantDto.setAlternatePhoneNumber(tenant.getAlternatePhoneNumber());
        getTenantDto.setAddressLine(tenant.getAddressLine());
        getTenantDto.setCity(tenant.getCity());
        getTenantDto.setState(tenant.getState());
        getTenantDto.setCountry(tenant.getCountry());
        getTenantDto.setPostalCode(tenant.getPostalCode());
        getTenantDto.setLatitude(tenant.getLatitude());
        getTenantDto.setLongitude(tenant.getLongitude());
        getTenantDto.setFssaiNo(tenant.getFssaiNo());
        getTenantDto.setGstNumber(tenant.getGstNumber());
        getTenantDto.setOperatingHours(tenant.getOperatingHours());
        getTenantDto.setIsDeliveryEnabled(tenant.getIsDeliveryEnabled());
        getTenantDto.setIsTakeawayEnabled(tenant.getIsTakeawayEnabled());
        getTenantDto.setUpdatedAt(tenant.getUpdatedAt());
        getTenantDto.setCreatedAt(tenant.getCreatedAt());
        getTenantDto.setCreatedBy(tenant.getCreatedBy().getId());
        getTenantDto.setUpdatedBy(tenant.getUpdatedBy().getId());


        if (tenant.getTenantSetupList() != null) {
            List<GetTenantSetupDto> tenantSetupDtoList = new ArrayList<>();
            List<TenantSetup> tenantSetupList = tenant.getTenantSetupList();
            for (TenantSetup tenantSetup : tenantSetupList) {
                GetTenantSetupDto tenantSetupDto = new GetTenantSetupDto();

                tenantSetupDto.setId(tenantSetup.getId());
                tenantSetupDto.setSetupCode(tenantSetup.getSetupCode());
                tenantSetupDto.setSetupDescription(tenantSetup.getSetupDescription());
                tenantSetupDto.setValue(tenantSetup.getValue());
                tenantSetupDto.setTenantId(tenant.getId());
                tenantSetupDtoList.add(tenantSetupDto);
            }
            getTenantDto.setTenantSetupDtoList(tenantSetupDtoList);
        }


        log.info("get Tenants successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getTenantDto);
    }

    @Override
    public BaseResponse<PageResponse<List<GetTenantDto>, CountDto>> getAllTenants(Integer pageNumber , Integer pageSize , String search) {


        log.info("fetching list of tenants and tenant setup");
        Pageable pageable = PageRequest.of(pageNumber-1,pageSize,Sort.by("id").ascending());

        Page<Tenants> tenantsPage ;
        if (search != null && !search.trim().isEmpty()) {

            tenantsPage = tenantsRepository.searchTenants(search,pageable);
        }
        else{
            tenantsPage =tenantsRepository.findAllByAndIsActiveTrue(pageable);
        }

        List<GetTenantDto> getTenantDtoList = new ArrayList<>();
        if (!tenantsPage.getContent().isEmpty()) {
            for (Tenants tenant : tenantsPage.getContent()) {

                GetTenantDto getTenantDto = new GetTenantDto();
                getTenantDto.setId(tenant.getId());
                getTenantDto.setTenantName(tenant.getTenantName());
                getTenantDto.setTenantCode(tenant.getTenantCode());
                getTenantDto.setClientId(tenant.getClient().getId());
                getTenantDto.setOutletType(tenant.getOutletType().getValue());
                getTenantDto.setStatus(tenant.getStatus().name());
                getTenantDto.setFoodType(tenant.getFoodType().name());
                getTenantDto.setPhoneNumber(tenant.getPhoneNumber());
                getTenantDto.setAlternatePhoneNumber(tenant.getAlternatePhoneNumber());
                getTenantDto.setAddressLine(tenant.getAddressLine());
                getTenantDto.setCity(tenant.getCity());
                getTenantDto.setState(tenant.getState());
                getTenantDto.setCountry(tenant.getCountry());
                getTenantDto.setPostalCode(tenant.getPostalCode());
                getTenantDto.setLatitude(tenant.getLatitude());
                getTenantDto.setLongitude(tenant.getLongitude());
                getTenantDto.setFssaiNo(tenant.getFssaiNo());
                getTenantDto.setGstNumber(tenant.getGstNumber());
                getTenantDto.setOperatingHours(tenant.getOperatingHours());
                getTenantDto.setIsDeliveryEnabled(tenant.getIsDeliveryEnabled());
                getTenantDto.setIsTakeawayEnabled(tenant.getIsTakeawayEnabled());
                getTenantDto.setUpdatedAt(tenant.getUpdatedAt());
                getTenantDto.setCreatedAt(tenant.getCreatedAt());
                getTenantDto.setCreatedBy(tenant.getCreatedBy().getId());
                getTenantDto.setUpdatedBy(tenant.getUpdatedBy().getId());

                if (tenant.getTenantSetupList() != null) {
                    List<GetTenantSetupDto> tenantSetupDtoList = new ArrayList<>();
                    List<TenantSetup> tenantSetupList = tenant.getTenantSetupList();
                    for (TenantSetup tenantSetup : tenantSetupList) {
                        GetTenantSetupDto tenantSetupDto = new GetTenantSetupDto();

                        tenantSetupDto.setId(tenantSetup.getId());
                        tenantSetupDto.setSetupCode(tenantSetup.getSetupCode());
                        tenantSetupDto.setSetupDescription(tenantSetup.getSetupDescription());
                        tenantSetupDto.setValue(tenantSetup.getValue());
                        tenantSetupDto.setTenantId(tenant.getId());
                        tenantSetupDtoList.add(tenantSetupDto);
                    }
                    getTenantDto.setTenantSetupDtoList(tenantSetupDtoList);
                }
                getTenantDtoList.add(getTenantDto);
            }
        }

        PageResponse<List<GetTenantDto>,CountDto> pageResponse = new PageResponse<>();

        pageResponse.setData(getTenantDtoList);
        pageResponse.setPage(tenantsPage.getNumber()+1);
        pageResponse.setTotalElements( tenantsPage.getTotalElements());
        pageResponse.setTotalPages(tenantsPage.getTotalPages());
        pageResponse.setHasNext(tenantsPage.hasNext());
        pageResponse.setHasPrevious(tenantsPage.hasPrevious());

        log.info("Fetching  List of tenants and tenant setup  successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, pageResponse);

    }

    @Override
    public ResponseEntity<CommonResponse> deleteTenants(Long id) {

        log.info("soft deleting tenant and tenant setup by id");

        Tenants tenant = tenantsRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("tenant is found"));

        tenant.setIsActive(Boolean.FALSE);
        tenant.setUpdatedAt(LocalDateTime.now());


        if (tenant.getTenantSetupList() != null) {
            for (TenantSetup setup : tenant.getTenantSetupList()) {
                setup.setIsActive(Boolean.FALSE);
            }
        }

        tenantsRepository.save(tenant);

        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("Tenant and its Setup soft deleted successfully");

        log.info("soft deleted completed");
        return ResponseEntity.ok(response);
    }
}
