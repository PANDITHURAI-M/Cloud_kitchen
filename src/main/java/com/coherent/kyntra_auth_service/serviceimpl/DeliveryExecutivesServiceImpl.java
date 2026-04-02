package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.GetDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.UpdateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.DeliveryExecutives;
import com.coherent.kyntra_auth_service.model.Tenants;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.enums.AvailabilityStatus;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.exception.UserNotFoundException;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.DeliveryExecutivesRepository;
import com.coherent.kyntra_auth_service.repository.TenantsRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.DeliveryExecutivesService;
import jakarta.validation.Valid;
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
public class DeliveryExecutivesServiceImpl implements DeliveryExecutivesService {


    private final DeliveryExecutivesRepository deliveryExecutivesRepository;
    private final UsersRepository usersRepository;
    private final ClientRepository clientRepository;
    private final TenantsRepository tenantsRepository;

    public DeliveryExecutivesServiceImpl(DeliveryExecutivesRepository deliveryExecutivesRepository, UsersRepository usersRepository, ClientRepository clientRepository, TenantsRepository tenantsRepository) {
        this.deliveryExecutivesRepository = deliveryExecutivesRepository;
        this.usersRepository = usersRepository;
        this.clientRepository = clientRepository;
        this.tenantsRepository = tenantsRepository;
    }

    private static final Logger log = LoggerFactory.getLogger(DeliveryExecutivesServiceImpl.class);

    @Override
    public ResponseEntity<CommonResponse> createDeliveryExecutives(CreateDeliveryExecutivesDto createDeliveryExecutivesDto) {

        log.info("started created DeliveryExecutives");

        DeliveryExecutives deliveryExecutives = new DeliveryExecutives();

        createPopulateField(deliveryExecutives, createDeliveryExecutivesDto);

        AvailabilityStatus status = AvailabilityStatus.fromJson(createDeliveryExecutivesDto.getAvailabilityStatus());
        deliveryExecutives.setAvailabilityStatus(status);
        deliveryExecutives.setIsActive(Boolean.TRUE);
        deliveryExecutives.setCreatedAt(LocalDateTime.now());
        deliveryExecutives.setUpdatedAt(LocalDateTime.now());

        Long loggedInUserId = UserContextHolder.getUserDto().getId();

        Users loggedInUser = usersRepository.findByIdAndIsActiveTrue(loggedInUserId)
                .orElseThrow(() -> new UserNotFoundException("Logged-in user not found"));

        deliveryExecutives.setCreatedBy(loggedInUser.getId());
        deliveryExecutives.setUpdatedBy(loggedInUser.getId());


        Users users = usersRepository.findByIdAndIsActiveTrue(createDeliveryExecutivesDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("users is not Found"));

        Client client = clientRepository.findByIdAndIsDeletedFalse(createDeliveryExecutivesDto.getClientId())
                .orElseThrow(() -> new NotFoundException(" client is not Found"));

        Tenants tenants = tenantsRepository.findByIdAndIsActiveTrue(createDeliveryExecutivesDto.getTenantId())
                .orElseThrow(() -> new NotFoundException("tenants is not Found"));

        deliveryExecutives.setUserId(users);
        deliveryExecutives.setTenantId(tenants);
        deliveryExecutives.setClientId(client);


        deliveryExecutivesRepository.save(deliveryExecutives);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        response.setMessage("Delivery executives created successfully");

        log.info("Delivery executives created successfully");

        return ResponseEntity.ok(response);
    }


    private void createPopulateField(DeliveryExecutives deliveryExecutives, CreateDeliveryExecutivesDto createDeliveryExecutivesDto) {


        deliveryExecutives.setVehicleType(createDeliveryExecutivesDto.getVehicleType());
        deliveryExecutives.setVehicleNumber(createDeliveryExecutivesDto.getVehicleNumber());
        deliveryExecutives.setLicenseNumber(createDeliveryExecutivesDto.getLicenseNumber());

        if (createDeliveryExecutivesDto.getAadharNumber() != null) {
            deliveryExecutives.setAadharNo(createDeliveryExecutivesDto.getAadharNumber());
        }

        deliveryExecutives.setIsVerified(Boolean.TRUE);

        deliveryExecutives.setCurrentLatitude(createDeliveryExecutivesDto.getCurrentLatitude());
        deliveryExecutives.setCurrentLongitude(createDeliveryExecutivesDto.getCurrentLongitude());
        deliveryExecutives.setLastLocationUpdate(createDeliveryExecutivesDto.getLastLocationUpdate());

    }

    @Override
    public ResponseEntity<CommonResponse> updateDeliveryExecutives(@Valid UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto) {


        log.info(" start updating DeliveryExecutives");
        nullChecking(updateDeliveryExecutivesDto);

        DeliveryExecutives deliveryExecutives = deliveryExecutivesRepository.findByIdAndIsActiveTrue(updateDeliveryExecutivesDto.getId())
                .orElseThrow(() -> new NotFoundException(" DeliveryExecutives id is not found"));

        populateDeliveryExecutiveFields(deliveryExecutives, updateDeliveryExecutivesDto);
        deliveryExecutives.setUpdatedAt(LocalDateTime.now());
        deliveryExecutives.setUserId(getActiveUser(updateDeliveryExecutivesDto));
        deliveryExecutives.setClientId(getClient(updateDeliveryExecutivesDto));
        deliveryExecutives.setTenantId(getTenant(updateDeliveryExecutivesDto));

        deliveryExecutivesRepository.save(deliveryExecutives);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        response.setMessage("Delivery executives updated successfully");

        log.info("Delivery executives successfully updated");

        return ResponseEntity.ok(response);

    }


    private void populateDeliveryExecutiveFields(DeliveryExecutives deliveryExecutives, UpdateDeliveryExecutivesDto dto) {
        deliveryExecutives.setVehicleType(dto.getVehicleType());
        deliveryExecutives.setVehicleNumber(dto.getVehicleNumber());
        deliveryExecutives.setLicenseNumber(dto.getLicenseNumber());

        if (dto.getAadharNumber() != null) {
            deliveryExecutives.setAadharNo(dto.getAadharNumber());
        }

        deliveryExecutives.setCurrentLatitude(dto.getCurrentLatitude());
        deliveryExecutives.setCurrentLongitude(dto.getCurrentLongitude());
        deliveryExecutives.setLastLocationUpdate(dto.getLastLocationUpdate());
        deliveryExecutives.setIsVerified(Boolean.TRUE);
    }


    private Users getActiveUser(UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto) {
        return usersRepository.findByIdAndIsActiveTrue(updateDeliveryExecutivesDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("users is not Found"));
    }

    private Client getClient(UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto) {
        return clientRepository.findByIdAndIsDeletedFalse(updateDeliveryExecutivesDto.getClientId())
                .orElseThrow(() -> new NotFoundException(" client is not Found"));
    }

    private Tenants getTenant(UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto) {
        return tenantsRepository.findByIdAndIsActiveTrue(updateDeliveryExecutivesDto.getTenantId())
                .orElseThrow(() -> new NotFoundException("tenants  is not Found"));
    }


    private void nullChecking(UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto) {

        if (updateDeliveryExecutivesDto == null) {
            log.error("updateDeliveryExecutivesDto is null ");
            throw new NullCheckException("updateDeliveryExecutivesDto must not be null");
        }

        if (updateDeliveryExecutivesDto.getUserId() == null) {
            log.error("updateDeliveryExecutivesDto.userId  is null ");
            throw new NullCheckException("updateDeliveryExecutivesDto.userId must not be null");
        }

        if (updateDeliveryExecutivesDto.getTenantId() == null) {
            log.error("updateDeliveryExecutivesDto.tenantId is null ");
            throw new NullCheckException("updateDeliveryExecutivesDto must not be null");
        }

        if (updateDeliveryExecutivesDto.getClientId() == null) {
            log.error("updateDeliveryExecutivesDto.clientId is null ");
            throw new NullCheckException("updateDeliveryExecutivesDto.clientId must not be null");
        }

    }

    @Override
    public BaseResponse<GetDeliveryExecutivesDto> getDeliveryExecutives(Long id) {

        DeliveryExecutives deliveryExecutives = deliveryExecutivesRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("deliveryExecutives is not found in this Id"));

        GetDeliveryExecutivesDto getDeliveryExecutivesDto = mapToDto(deliveryExecutives);

        log.info("Fetching deliveryExecutives Successfully ");

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, getDeliveryExecutivesDto);
    }

    @Override
    public BaseResponse<PageResponse<List<GetDeliveryExecutivesDto>, CountDto>> getAllDeliveryExecutives(Integer pageNumber, Integer pageSize, String search) {

        log.info(" Started Fetching List of DeliveryExecutives");
        Pageable pageable = PageRequest.of(pageNumber-1,pageSize);

        Page<DeliveryExecutives> deliveryExecutivesPage;

        if (search != null && !search.trim().isEmpty()) {
            deliveryExecutivesPage = deliveryExecutivesRepository.searchDeliveryExecutives(search, pageable);
        } else {
            deliveryExecutivesPage = deliveryExecutivesRepository.findAllByAndIsActiveTrue(pageable);
        }

        List<GetDeliveryExecutivesDto> getDeliveryExecutivesDtoList = new ArrayList<>();
        if (!deliveryExecutivesPage.getContent().isEmpty()) {
            for (DeliveryExecutives deliveryExecutives : deliveryExecutivesPage.getContent()) {
                GetDeliveryExecutivesDto getDeliveryExecutivesDto = mapToDto(deliveryExecutives);
                getDeliveryExecutivesDtoList.add(getDeliveryExecutivesDto);
            }
        }

        PageResponse<List<GetDeliveryExecutivesDto>,CountDto> pageResponse = new PageResponse<>();

        pageResponse.setData(getDeliveryExecutivesDtoList);
        pageResponse.setPage(deliveryExecutivesPage.getNumber()+1);
        pageResponse.setTotalElements(deliveryExecutivesPage.getTotalElements());
        pageResponse.setTotalPages(deliveryExecutivesPage.getTotalPages());
        pageResponse.setHasNext(deliveryExecutivesPage.hasNext());
        pageResponse.setHasPrevious(deliveryExecutivesPage.hasPrevious());

        log.info("Fetching List of  deliveryExecutives Successfully ");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, pageResponse);
    }


    private GetDeliveryExecutivesDto mapToDto(DeliveryExecutives deliveryExecutives) {

        GetDeliveryExecutivesDto getDeliveryExecutivesDto = new GetDeliveryExecutivesDto();
        getDeliveryExecutivesDto.setId(deliveryExecutives.getId());
        getDeliveryExecutivesDto.setVehicleType(deliveryExecutives.getVehicleType());
        getDeliveryExecutivesDto.setVehicleNumber(deliveryExecutives.getVehicleNumber());
        getDeliveryExecutivesDto.setLicenseNumber(deliveryExecutives.getLicenseNumber());
        getDeliveryExecutivesDto.setAadharNumber(deliveryExecutives.getAadharNo());
        getDeliveryExecutivesDto.setIsVerified(deliveryExecutives.getIsVerified());
        getDeliveryExecutivesDto.setAvailabilityStatus(deliveryExecutives.getAvailabilityStatus().name());
        getDeliveryExecutivesDto.setCurrentLatitude(deliveryExecutives.getCurrentLatitude());
        getDeliveryExecutivesDto.setCurrentLongitude(deliveryExecutives.getCurrentLongitude());
        getDeliveryExecutivesDto.setLastLocationUpdate(deliveryExecutives.getLastLocationUpdate());
        getDeliveryExecutivesDto.setCreatedBy(deliveryExecutives.getCreatedBy());
        getDeliveryExecutivesDto.setUpdatedBy(deliveryExecutives.getUpdatedBy());
        getDeliveryExecutivesDto.setCreatedAt(deliveryExecutives.getCreatedAt());
        getDeliveryExecutivesDto.setUpdatedAt(deliveryExecutives.getUpdatedAt());
        getDeliveryExecutivesDto.setClientId(deliveryExecutives.getClientId().getId());
        getDeliveryExecutivesDto.setTenantId(deliveryExecutives.getTenantId().getId());
        getDeliveryExecutivesDto.setUserId(deliveryExecutives.getUserId().getId());
        getDeliveryExecutivesDto.setIsActive(deliveryExecutives.getIsActive());

        return getDeliveryExecutivesDto;
    }


    @Override
    public ResponseEntity<CommonResponse> deleteDeliveryExecutives(Long id) {

        log.info(" Start Deleting DeliveryExecutives ");
        DeliveryExecutives deliveryExecutives = deliveryExecutivesRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("DeliveryExecutives is not Found"));

        deliveryExecutives.setIsActive(Boolean.FALSE);
        deliveryExecutivesRepository.save(deliveryExecutives);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        response.setMessage("Delivery executives deleted successfully");

        log.info("Delivery executives successfully Deleted");
        return ResponseEntity.ok(response);
    }
}
