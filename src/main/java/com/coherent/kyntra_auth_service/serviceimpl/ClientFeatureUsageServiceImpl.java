package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.ClientFeatureUsageDto;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.exception.ClientNotFoundException;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.repository.ClientFeatureUsageRepository;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.FeatureFlagRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.ClientFeatureUsageService;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClientFeatureUsageServiceImpl implements ClientFeatureUsageService {

    private final ClientFeatureUsageRepository clientFeatureUsageRepository;

    private final ClientRepository  clientRepository;

    private final FeatureFlagRepository featureFlagRepository;

    private final Logger log = LoggerFactory.getLogger(ClientFeatureUsageServiceImpl.class);

    public ClientFeatureUsageServiceImpl(ClientFeatureUsageRepository clientFeatureUsageRepository, ClientRepository clientRepository, FeatureFlagRepository featureFlagRepository) {
        this.clientFeatureUsageRepository = clientFeatureUsageRepository;
        this.clientRepository = clientRepository;
        this.featureFlagRepository = featureFlagRepository;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createClientUsage(ClientFeatureUsageDto clientFeatureUsageDto) {

        log.info("Client Feature Usage Creating Method Started...");

        if(clientFeatureUsageDto==null){
            log.error("Client Feature usage must not be null");
            throw new NullCheckException("Client Feature usage must not be null");
        }

        if(clientFeatureUsageDto.getClientId()==null){
            log.error("Client Must not be null");
            throw new NullCheckException("Client Must not be null");
        }

        if(clientFeatureUsageDto.getFeatureFlagId()==null){
            log.error("Feature flag Must not be null");
            throw new NullCheckException("Feature flag Must not be null");
        }

        Client dbClient =clientRepository.findByIdAndIsDeletedFalse(clientFeatureUsageDto.getClientId())
                .orElseThrow(()->new ClientNotFoundException("Client not found for the id : "+clientFeatureUsageDto.getClientId()));

        FeatureFlags dbFeature = featureFlagRepository.findByIdAndIsActiveTrue(clientFeatureUsageDto
                .getFeatureFlagId()).orElseThrow(()->new IdNotFoundException("Feature Flag not found for the id : "+clientFeatureUsageDto.getFeatureFlagId()));

        ClientFeatureUsage clientFeatureUsage = new ClientFeatureUsage();

        clientFeatureUsage.setClient(dbClient);
        clientFeatureUsage.setFeatureFlag(dbFeature);
        clientFeatureUsage.setUsageCount(clientFeatureUsageDto.getUsageCount());
        clientFeatureUsage.setPeriodType(clientFeatureUsageDto.getPeriodType());
        clientFeatureUsage.setLastResetAt(LocalDateTime.now());
        clientFeatureUsage.setNextResetAt(null);

        clientFeatureUsageRepository.save(clientFeatureUsage);

        log.info("Client Feature Usage Creating Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.FEATURE+CommonConstants.CREATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public  ResponseEntity<@NonNull BaseResponse<String>> updateClientUsage(ClientFeatureUsageDto clientFeatureUsageDto) {

        log.info("Client Feature Usage Updating Method Started...");

        if(clientFeatureUsageDto==null){
            log.error("Client Feature usage must not be null ");
            throw new NullCheckException("Client Feature usage must not be null");
        }

        if(clientFeatureUsageDto.getClientId()==null){
            log.error("Client Must not be null ");
            throw new NullCheckException("Client Must not be null");
        }

        if(clientFeatureUsageDto.getFeatureFlagId()==null){
            log.error("Feature flag Must not be null ");
            throw new NullCheckException("Feature flag Must not be null");
        }

        ClientFeatureUsage dbClientFeatureUsage = clientFeatureUsageRepository.findById(clientFeatureUsageDto.getUsageId())
                .orElseThrow(()->new IdNotFoundException("Client Feature Usage Id :  "+clientFeatureUsageDto.getUsageId()+" not found "));

        Client dbClient =clientRepository.findByIdAndIsDeletedFalse(clientFeatureUsageDto.getClientId())
                .orElseThrow(()->new ClientNotFoundException("Client not found for the id : "+clientFeatureUsageDto.getClientId()));

        FeatureFlags dbFeature = featureFlagRepository.findByIdAndIsActiveTrue(clientFeatureUsageDto
                .getFeatureFlagId()).orElseThrow(()->new IdNotFoundException("Feature Flag not found for the id : "+clientFeatureUsageDto.getFeatureFlagId()));

        dbClientFeatureUsage.setClient(dbClient);
        dbClientFeatureUsage.setFeatureFlag(dbFeature);
        dbClientFeatureUsage.setUsageCount(clientFeatureUsageDto.getUsageCount());
        dbClientFeatureUsage.setPeriodType(clientFeatureUsageDto.getPeriodType());
        dbClientFeatureUsage.setLastResetAt(LocalDateTime.now());
        dbClientFeatureUsage.setNextResetAt(null);

        clientFeatureUsageRepository.save(dbClientFeatureUsage);

        log.info("Client Feature Usage Updating Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.FEATURE+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<ClientFeatureUsageDto>> getClientUsage(Long id) {

        log.info("Get Client Feature Usage Method Started...");

        if(id==null){
            log.error("Client Id must not be null");
            throw new NullCheckException("Client Id must not be null");
        }

        ClientFeatureUsage dbClientFeatureUsage = clientFeatureUsageRepository.findById(id)
                .orElseThrow(()->new IdNotFoundException("Client Feature Usage Id : "+id+" not found"));

        ClientFeatureUsageDto clientFeatureUsageDto = new ClientFeatureUsageDto();
        clientFeatureUsageDto.setUsageId(dbClientFeatureUsage.getUsageId());
        clientFeatureUsageDto.setClientId(dbClientFeatureUsage.getClient().getId());
        clientFeatureUsageDto.setFeatureFlagId(dbClientFeatureUsage.getFeatureFlag().getId());
        clientFeatureUsageDto.setPeriodType(dbClientFeatureUsage.getPeriodType());
        clientFeatureUsageDto.setLastResetAt(dbClientFeatureUsage.getLastResetAt());
        clientFeatureUsageDto.setNextResetAt(dbClientFeatureUsage.getNextResetAt());
        clientFeatureUsageDto.setUsageCount(dbClientFeatureUsage.getUsageCount());

        log.info("Get Client Feature Usage Method Ended...");

        BaseResponse<ClientFeatureUsageDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,clientFeatureUsageDto);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<List<ClientFeatureUsageDto>>>  getAll() {
        log.info("Get All Client Feature Usage Method Started...");
        List<ClientFeatureUsageDto> result = new ArrayList<>();
        List<ClientFeatureUsage> dbList = clientFeatureUsageRepository.findAll();
        if(!dbList.isEmpty()){
            for(ClientFeatureUsage dbClientFeatureUsage : dbList){
                ClientFeatureUsageDto clientFeatureUsageDto = new ClientFeatureUsageDto();
                clientFeatureUsageDto.setUsageId(dbClientFeatureUsage.getUsageId());
                clientFeatureUsageDto.setClientId(dbClientFeatureUsage.getClient().getId());
                clientFeatureUsageDto.setFeatureFlagId(dbClientFeatureUsage.getFeatureFlag().getId());
                clientFeatureUsageDto.setPeriodType(dbClientFeatureUsage.getPeriodType());
                clientFeatureUsageDto.setLastResetAt(dbClientFeatureUsage.getLastResetAt());
                clientFeatureUsageDto.setNextResetAt(dbClientFeatureUsage.getNextResetAt());
                clientFeatureUsageDto.setUsageCount(dbClientFeatureUsage.getUsageCount());
                result.add(clientFeatureUsageDto);
            }
        }
        log.info("Get All Client Feature Usage Method Ended...");
        BaseResponse<List<ClientFeatureUsageDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,result);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> deleteClientUsage(Long id) {
        log.info("Delete Client Feature Usage Method Started...");

        if(id==null){
            log.error("Client Id must not be null ");
            throw new NullCheckException("Client Id must not be null");
        }

        ClientFeatureUsage dbClientFeatureUsage = clientFeatureUsageRepository.findById(id)
                .orElseThrow(()->new IdNotFoundException("Client Feature Usage Id : "+id+" not found"));

        clientFeatureUsageRepository.delete(dbClientFeatureUsage);
        log.info("Delete Client Feature Usage Method Ended...");
        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.FEATURE_ID+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }

}
