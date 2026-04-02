package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatePartnersDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.AggregatorPartners;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.Tenants;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.AggregatorPartnersRepository;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.TenantsRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.AggregatorPartnersService;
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
public class AggregatorPartnersServiceImpl implements AggregatorPartnersService {


    private static final Logger log = LoggerFactory.getLogger(AggregatorPartnersServiceImpl.class);

    private final TenantsRepository tenantsRepository;
    private final ClientRepository clientRepository;
    private final AggregatorPartnersRepository aggregatorPartnersRepository;
    private final UsersRepository usersRepository;

    public AggregatorPartnersServiceImpl(TenantsRepository tenantsRepository, ClientRepository clientRepository, AggregatorPartnersRepository aggregatorPartnersRepository, UsersRepository usersRepository) {
        this.tenantsRepository = tenantsRepository;
        this.clientRepository = clientRepository;
        this.aggregatorPartnersRepository = aggregatorPartnersRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ResponseEntity<CommonResponse> saveAggregatorPartners(CreateAggregatorPartnersDto createAggregatorPartnersDto) {

        log.info("Started Creating AggregatorPartners");
        AggregatorPartners aggregatorPartners = new AggregatorPartners();

        aggregatorPartners.setName(createAggregatorPartnersDto.getName());
        aggregatorPartners.setApiKey(createAggregatorPartnersDto.getApiKey());

        aggregatorPartners.setApiEndPoint(createAggregatorPartnersDto.getApiEndPoint());

        aggregatorPartners.setApiAuthType(createAggregatorPartnersDto.getApiAuthType());
        aggregatorPartners.setCommissionPercentage(createAggregatorPartnersDto.getCommissionPercentage());
        aggregatorPartners.setIsActive(Boolean.TRUE);
        aggregatorPartners.setCreatedAt(LocalDateTime.now());
        aggregatorPartners.setUpdatedAt(LocalDateTime.now());

        Long userId = UserContextHolder.getUserDto().getId();
       Users user =usersRepository.findById(userId).orElseThrow(()-> new NotFoundException("userId is not found"));
        if(user!=null) {
            aggregatorPartners.setCreatedBy(user.getId());
            aggregatorPartners.setUpdatedBy(user.getId());
        }

        if (createAggregatorPartnersDto.getTenantId() != null) {

            Tenants tenants = tenantsRepository.findByIdAndIsActiveTrue(createAggregatorPartnersDto.getTenantId())
                    .orElseThrow(() -> new NotFoundException("tenant id is not found"));
            aggregatorPartners.setTenant(tenants);
        }

        if (createAggregatorPartnersDto.getClientId() != null) {

            Client client = clientRepository.findById(createAggregatorPartnersDto.getClientId())
                    .orElseThrow(() -> new NotFoundException("client id is not found"));
            aggregatorPartners.setClient(client);
        }

        aggregatorPartnersRepository.save(aggregatorPartners);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS);
        response.setMessage("Aggregator partners created successfully");

        log.info("Aggregator partners saved successfully");

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<CommonResponse> updateAggregatorPartners(UpdateAggregatorPartnersDto updateAggregatorPartnersDto) {

        AggregatorPartners aggregatorPartners = aggregatorPartnersRepository.findByIdAndIsActiveTrue(updateAggregatorPartnersDto.getId())
                .orElseThrow(() -> new NotFoundException("aggregatorPartners id is not Found"));

        aggregatorPartners.setName(updateAggregatorPartnersDto.getName());
        aggregatorPartners.setApiKey(updateAggregatorPartnersDto.getApiKey());
        aggregatorPartners.setApiEndPoint(updateAggregatorPartnersDto.getApiEndPoint());
        aggregatorPartners.setApiAuthType(updateAggregatorPartnersDto.getApiAuthType());
        aggregatorPartners.setCommissionPercentage(updateAggregatorPartnersDto.getCommissionPercentage());
        aggregatorPartners.setIsActive(Boolean.TRUE);
        aggregatorPartners.setUpdatedAt(LocalDateTime.now());


        if (updateAggregatorPartnersDto.getTenantId() != null) {

            Tenants tenants = tenantsRepository.findByIdAndIsActiveTrue(updateAggregatorPartnersDto.getTenantId())
                    .orElseThrow(() -> new NotFoundException("tenant id is not found"));
            aggregatorPartners.setTenant(tenants);
        }

        if (updateAggregatorPartnersDto.getClientId() != null) {

            Client client = clientRepository.findById(updateAggregatorPartnersDto.getClientId())
                    .orElseThrow(() -> new NotFoundException("client id is not found"));
            aggregatorPartners.setClient(client);
        }

        aggregatorPartnersRepository.save(aggregatorPartners);

        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("Aggregator partners updated successfully");

        log.info("Aggregator partners updated successfully");

        return ResponseEntity.ok(response);

    }

    @Override
    public BaseResponse<GetAggregatePartnersDto> getAggregatePartners(Long id) {

        AggregatorPartners aggregatorPartners = aggregatorPartnersRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("aggregate partners is not not found"));

        GetAggregatePartnersDto getAggregatePartnersDto = new GetAggregatePartnersDto();
        getAggregatePartnersDto.setId(aggregatorPartners.getId());
        getAggregatePartnersDto.setName(aggregatorPartners.getName());
        getAggregatePartnersDto.setApiKey(aggregatorPartners.getApiKey());
        getAggregatePartnersDto.setApiEndPoint(aggregatorPartners.getApiEndPoint());
        getAggregatePartnersDto.setApiAuthType(aggregatorPartners.getApiAuthType());
        getAggregatePartnersDto.setCommissionPercentage(aggregatorPartners.getCommissionPercentage());
        getAggregatePartnersDto.setIsActive(aggregatorPartners.getIsActive());
        getAggregatePartnersDto.setCreatedAt(aggregatorPartners.getCreatedAt());
        getAggregatePartnersDto.setUpdatedAt(aggregatorPartners.getUpdatedAt());
        getAggregatePartnersDto.setCreatedBy(aggregatorPartners.getCreatedBy());
        getAggregatePartnersDto.setUpdatedBy(aggregatorPartners.getUpdatedBy());

        if (aggregatorPartners.getTenant() != null) {
            getAggregatePartnersDto.setTenantId(aggregatorPartners.getId());
        }

        if (aggregatorPartners.getClient() != null) {
            getAggregatePartnersDto.setClientId(aggregatorPartners.getId());
        }

        log.info("fetching aggregate partners is successfully");

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getAggregatePartnersDto);
    }

    @Override
    public BaseResponse<PageResponse<List<GetAggregatePartnersDto>, CountDto>> getAllAggregatePartners(Integer pageNumber, Integer pageSize, String search) {

        log.info(" Started fetching List aggregate partners");

        Pageable pageable = PageRequest.of(pageSize,pageNumber-1);

        Page<AggregatorPartners>  aggregatorPartnersPage;

        if(search!=null && !search.trim().isEmpty() ){

            aggregatorPartnersPage = aggregatorPartnersRepository.searchAggregatorPartners(search.trim(),pageable);
        }
        else{

            aggregatorPartnersPage = aggregatorPartnersRepository.findAllByAndIsActiveTrue(pageable);
        }

        List<GetAggregatePartnersDto> getAggregatePartnersDtoList = new ArrayList<>();
        if (!aggregatorPartnersPage.getContent().isEmpty()) {
            for (AggregatorPartners aggregatorPartners : aggregatorPartnersPage.getContent()) {
                GetAggregatePartnersDto aggregatePartnersDto = new GetAggregatePartnersDto();
                aggregatePartnersDto.setId(aggregatorPartners.getId());
                aggregatePartnersDto.setName(aggregatorPartners.getName());
                aggregatePartnersDto.setApiKey(aggregatorPartners.getApiKey());
                aggregatePartnersDto.setApiEndPoint(aggregatorPartners.getApiEndPoint());
                aggregatePartnersDto.setApiAuthType(aggregatorPartners.getApiAuthType());
                aggregatePartnersDto.setCommissionPercentage(aggregatorPartners.getCommissionPercentage());
                aggregatePartnersDto.setIsActive(aggregatorPartners.getIsActive());
                aggregatePartnersDto.setCreatedAt(aggregatorPartners.getCreatedAt());
                aggregatePartnersDto.setUpdatedAt(aggregatorPartners.getUpdatedAt());
                aggregatePartnersDto.setCreatedBy(aggregatorPartners.getCreatedBy());
                aggregatePartnersDto.setUpdatedBy(aggregatorPartners.getUpdatedBy());

                if (aggregatorPartners.getTenant() != null) {
                    aggregatePartnersDto.setTenantId(aggregatorPartners.getTenant().getId());
                }

                if (aggregatorPartners.getClient() != null) {
                    aggregatePartnersDto.setClientId(aggregatorPartners.getClient().getId());
                }

                getAggregatePartnersDtoList.add(aggregatePartnersDto);
            }
        }

        PageResponse<List<GetAggregatePartnersDto>,CountDto> pageResponse =
                new PageResponse<>();

        pageResponse.setData(getAggregatePartnersDtoList);
        pageResponse.setPage(aggregatorPartnersPage.getNumber()+1);
        pageResponse.setTotalElements(aggregatorPartnersPage.getTotalElements());
        pageResponse.setTotalPages(aggregatorPartnersPage.getTotalPages());
        pageResponse.setHasNext(aggregatorPartnersPage.hasNext());
        pageResponse.setHasPrevious(aggregatorPartnersPage.hasPrevious());

        log.info("fetching aggregate partners Successfully");

        return new BaseResponse<>(
                CommonConstants.STATUS_SUCCESS_CODE,
                CommonConstants.SUCCESS,
                pageResponse);
    }



    @Override
    public ResponseEntity<CommonResponse> deleteAggregatorPartners(Long id) {

        log.info(" started Deleting aggregatorPartners ");

        AggregatorPartners aggregatorPartners = aggregatorPartnersRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("aggregator is not found"));

        aggregatorPartners.setIsActive(Boolean.FALSE);
        aggregatorPartnersRepository.save(aggregatorPartners);

        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("Aggregator partners deleted successfully");

        log.info("Aggregator partners deleted successfully");

        return ResponseEntity.ok(response);
    }

}
