package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.ClientSubscriptionPlanMappingDto;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.ClientSubscriptionPlanMapping;
import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.ClientSubscriptionPlanMappingRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionPlanRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.ClientSubscriptionMappingService;
import com.coherent.kyntra_auth_service.util.Status;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class ClientSubscriptionMappingServiceImpl implements ClientSubscriptionMappingService {

    private final Logger log = LoggerFactory.getLogger(ClientSubscriptionMappingServiceImpl.class);

    private final ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository;

    private final SubscriptionPlanRepository subscriptionPlanRepository;

    private final ClientRepository clientRepository;

    public ClientSubscriptionMappingServiceImpl(ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository, SubscriptionPlanRepository subscriptionPlanRepository, ClientRepository clientRepository) {
        this.clientSubscriptionPlanMappingRepository = clientSubscriptionPlanMappingRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createClientSubscription(ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto) {

        log.info("Client Subscription Method Started...");

        if (clientSubscriptionPlanMappingDto.getSubscriptionPlanId() == null) {
            log.error("Subscription Plan must not be null");
            throw new NullCheckException("Subscription Plan must not be null");
        }

        if (clientSubscriptionPlanMappingDto.getClientId() == null) {
            log.error("Client Id Must not be null");
            throw new NullCheckException("Client Id Must not be null");
        }

        ClientSubscriptionPlanMapping clientSubscriptionPlanMapping = new ClientSubscriptionPlanMapping();

        //Checking Client
        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(clientSubscriptionPlanMappingDto.getClientId())
                .orElseThrow(()->new IdNotFoundException("Client Id : "+clientSubscriptionPlanMappingDto.getClientId()+" not found "));
        //Checking Subscription
        SubscriptionPlans dbSubscription = subscriptionPlanRepository.findByIdAndIsDeletedFalse(clientSubscriptionPlanMappingDto.getSubscriptionPlanId())
                .orElseThrow(()->new IdNotFoundException("Subscription Id : "+clientSubscriptionPlanMappingDto.getSubscriptionPlanId()+" not found "));

        clientSubscriptionPlanMapping.setSubscriptionPlanId(dbSubscription);
        clientSubscriptionPlanMapping.setClientId(dbClient);
        clientSubscriptionPlanMapping.setSubscriptionStartDate(LocalDateTime.now());
        clientSubscriptionPlanMapping.setSubscriptionEndDate(clientSubscriptionPlanMappingDto.getSubscriptionEndDate());
        clientSubscriptionPlanMapping.setStatus(Status.ACTIVE.toString());

        clientSubscriptionPlanMappingRepository.save(clientSubscriptionPlanMapping);

        log.info("Client Subscription Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS,CommonConstants.CLIENT_SUBSCRIPTION+CommonConstants.CREATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> updateClientSubscription(ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto) {

        log.info("Client Subscription Updating Method Started...");

        if(clientSubscriptionPlanMappingDto==null){
            log.error("Client Subscription Plan must not be null ");
            throw new NullCheckException("Client Subscription Plan must not be null ");
        }

        if (clientSubscriptionPlanMappingDto.getSubscriptionPlanId() == null) {
            log.error("Subscription Plan must not be null ");
            throw new NullCheckException("Subscription Plan must not be null");
        }


        if (clientSubscriptionPlanMappingDto.getClientId() == null) {
            log.error("Client Id Must not be null ");
            throw new NullCheckException("Client Id Must not be null");
        }

        ClientSubscriptionPlanMapping dbMapping = clientSubscriptionPlanMappingRepository.findById(clientSubscriptionPlanMappingDto.getId())
                .orElseThrow(()->new IdNotFoundException("Client Subscription Id :  "+clientSubscriptionPlanMappingDto.getId()+"not found "));

        //Checking client
        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(clientSubscriptionPlanMappingDto.getClientId())
                .orElseThrow(()->new IdNotFoundException("Client Id : "+clientSubscriptionPlanMappingDto.getClientId()+" not  found"));
        //Checking Subscription
        SubscriptionPlans dbSubscription = subscriptionPlanRepository.findByIdAndIsDeletedFalse(clientSubscriptionPlanMappingDto.getSubscriptionPlanId())
                .orElseThrow(()->new IdNotFoundException("Subscription Id : "+clientSubscriptionPlanMappingDto.getSubscriptionPlanId()+" not found !"));

        dbMapping.setSubscriptionPlanId(dbSubscription);
        dbMapping.setClientId(dbClient);
        dbMapping.setSubscriptionStartDate(LocalDateTime.now());
        dbMapping.setSubscriptionEndDate(clientSubscriptionPlanMappingDto.getSubscriptionEndDate());

        clientSubscriptionPlanMappingRepository.save(dbMapping);

        log.info("Client Subscription Updating Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT_SUBSCRIPTION+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteClientSubscription(Long id) {

        log.info("Client Subscription Deleting Method Started...");

        if(id==null){
            log.error("Client Subscription must not be null ");
            throw new NullCheckException("Client Subscription must not be null ");
        }

        ClientSubscriptionPlanMapping dbMapping = clientSubscriptionPlanMappingRepository.findById(id)
                .orElseThrow(()->new IdNotFoundException("Client Subscription Id :"+id+" not found"));
        dbMapping.setStatus(Status.INACTIVE.toString());
        clientSubscriptionPlanMappingRepository.save(dbMapping);

        log.info("Client Id={} Deleted ",id);
        log.info("Client Subscription Deleting Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.SUBSCRIPTION_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<ClientSubscriptionPlanMappingDto>>  getClientSubscription(Long clientSubscriptionId) {

        log.info("Client Subscription Get All Method Started...");

        if(clientSubscriptionId==null){
            log.error("Client Subscription Id must not be null ");
            throw new NullCheckException("Client Subscription Id must not be null ");
        }

        ClientSubscriptionPlanMapping dbMapping = clientSubscriptionPlanMappingRepository.findById(clientSubscriptionId)
                .orElseThrow(()->new IdNotFoundException("Client Subscription Id : "+clientSubscriptionId+" not found"));

        ClientSubscriptionPlanMappingDto clientSubscriptionPlanMappingDto = new ClientSubscriptionPlanMappingDto();
        if(Objects.equals(dbMapping.getStatus(), Status.ACTIVE.toString())) {
            clientSubscriptionPlanMappingDto.setId(dbMapping.getId());
            clientSubscriptionPlanMappingDto.setClientId(dbMapping.getClientId().getId());
            clientSubscriptionPlanMappingDto.setSubscriptionPlanId(dbMapping.getSubscriptionPlanId().getId());
            clientSubscriptionPlanMappingDto.setSubscriptionStartDate(dbMapping.getSubscriptionStartDate());
            clientSubscriptionPlanMappingDto.setSubscriptionEndDate(dbMapping.getSubscriptionEndDate());
        }

        log.info("Client Subscription Get All Method Ended...");
        BaseResponse<ClientSubscriptionPlanMappingDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,clientSubscriptionPlanMappingDto);
        return ResponseEntity.ok(response);
    }

}
