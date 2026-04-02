package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.config.UserContextHolder;
import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.ClientDto;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.enums.ClientType;
import com.coherent.kyntra_auth_service.model.Client;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.exception.ClientNotFoundException;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.ClientService;
import com.coherent.kyntra_auth_service.util.Status;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final Logger log = LoggerFactory.getLogger(ClientServiceImpl.class);
    private final UsersRepository  usersRepository;
    private final S3Service s3Service;
    private final ClientRepository clientRepository;

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>> createClient(ClientDto clientDto,MultipartFile files) throws IOException {
        log.info(CommonConstants.CLIENT+CommonConstants.CREATE_METHOD_STARTED);

        if(clientDto==null){
            log.error("Client Details are null");
            throw new ClientNotFoundException("Client Details Required");
        }
        log.info("Client Creation Started");
        Client client = new Client();
        client.setClientName(clientDto.getClientName());
        client.setEmail(clientDto.getEmail());
        client.setAddress(clientDto.getAddress());
        client.setCity(clientDto.getCity());
        client.setPhoneNumber(clientDto.getPhoneNumber());
        client.setCountry(clientDto.getCountry());
        client.setState(clientDto.getState());
        client.setAlternatePhoneNumber(clientDto.getAlternatePhoneNumber());
        client.setCreatedAt(LocalDateTime.now());
        client.setTaxId(clientDto.getTaxId());
        client.setBusinessName(clientDto.getBusinessName());
        client.setClientTypeId(ClientType.valueOf(clientDto.getClientTypeId().toUpperCase()));
        client.setStatus(Status.ACTIVE);
        client.setTaxId(clientDto.getTaxId());
        client.setState(clientDto.getState());
        client.setIsDeleted(Boolean.FALSE);
        client.setBusinessRegistrationNumber(clientDto.getBusinessRegistrationNumber());
        client.setPostalCode(clientDto.getPostalCode());
        client.setUpdatedAt(LocalDateTime.now());

        Long id = UserContextHolder.getUserDto().getId();

        Users dbUser= usersRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(()->
                        {
                            log.info("User id Not found :{} ",clientDto.getUpdatedBy());
                            return new UsernameNotFoundException("User id Not found : "+clientDto.getUpdatedBy());
                        }
                );

        client.setUpdatedBy(dbUser.getId());
        client.setCreatedBy(dbUser.getId());

        clientRepository.save(client);
        log.info("Client Created");
        if(files!=null
        ){
            String logoS3Url = s3Service.uploadFile(files,client.getId());
            client.setLogoUrl(logoS3Url);
            clientRepository.save(client);
            log.info("Client logo saved successfully");
        }
        log.info("Create Client Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.CREATED);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>>  updateClient(ClientDto clientDto,Map<String,MultipartFile> files) throws IOException {

        log.info("Client Update method started");

        if(clientDto==null){
            log.info("Updating Client Details are null");
            throw new NullCheckException("Client Details Must not be null");
        }

        if(clientDto.getId()==null){
            log.info("Client id must not be null");
            throw new NullCheckException("Client id must not be null");
        }
        if(files.isEmpty()){
            log.info("Files Should not be empty");
            throw new NullCheckException("Files Should not be empty");
        }

        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(clientDto.getId())
                .orElseThrow(()->new IdNotFoundException("Client Id :  "+clientDto.getId()+" not fount"));

        dbClient.setClientName(clientDto.getClientName());
        dbClient.setEmail(clientDto.getEmail());
        dbClient.setAddress(clientDto.getAddress());
        dbClient.setCity(clientDto.getCity());
        dbClient.setState(clientDto.getState());
        dbClient.setPhoneNumber(clientDto.getPhoneNumber());
        dbClient.setCountry(clientDto.getCountry());
        dbClient.setAlternatePhoneNumber(clientDto.getAlternatePhoneNumber());
        dbClient.setTaxId(clientDto.getTaxId());
        dbClient.setOnBoardingCompleted(clientDto.getOnBoardingCompleted());
        dbClient.setBusinessName(clientDto.getBusinessName());
        dbClient.setClientTypeId(ClientType.valueOf(clientDto.getClientTypeId().toUpperCase()));
        dbClient.setStatus(Status.ACTIVE);
        dbClient.setTaxId(clientDto.getTaxId());
        dbClient.setBusinessRegistrationNumber(clientDto.getBusinessRegistrationNumber());
        dbClient.setPostalCode(clientDto.getPostalCode());
        dbClient.setLogoUrl(s3Service.uploadFile(files.get("logoUrl"), dbClient.getId()));
        dbClient.setUpdatedAt(LocalDateTime.now());


        Long id = UserContextHolder.getUserDto().getId();
        Users dbUser= usersRepository.findById(id).orElseThrow(()->new UsernameNotFoundException("User id Not found : "+clientDto.getUpdatedBy()));

        dbClient.setUpdatedBy(dbUser.getId());

        clientRepository.save(dbClient);
        log.info("Client Details Updated ");
        log.info("Client Update Method Ended...");

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+CommonConstants.UPDATED);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<BaseResponse<ClientDto>> getClient(Long clientId) {

        log.info("Get Client Method Started");

        if(clientId==null){
            log.error("Client id should not be null");
            throw  new NullCheckException("Client id should not be null");
        }

        Client dbClient =clientRepository.findByIdAndIsDeletedFalse(clientId).orElseThrow(()-> new IdNotFoundException("Client id : "+clientId+" not found "));
        ClientDto clientDto = extractClientDto(dbClient);

        log.info("Get Client Method Ended");
        BaseResponse<ClientDto> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,clientDto);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<ClientDto>, CountDto>>> getAllClient(int page, int size, String search) {
        log.info("Get All Clients Method Started");
        Pageable pageable = PageRequest.of(page-1,size);
        List<ClientDto> result;
        Page<Client> dbList ;

        if(search!=null &&  !search.isBlank()){
            dbList = clientRepository.findBySearch(pageable,"%"+search+"%");
        }else{
         dbList = clientRepository.findAll(pageable);
        }
        Object dbCount = clientRepository.findCount();
        Object[] countList = (Object[])dbCount;
        CountDto countDto = new CountDto();
        countDto.setTotalCount(((Number)countList[0]).longValue());
        countDto.setActiveCount(((Number)countList[1]).longValue());
        countDto.setInActiveCount(((Number)countList[2]).longValue());
         result = dbList.getContent()
                .stream()
                .map(this::extractClientDto)
                .toList();

        PageResponse<List<ClientDto>,CountDto> pageResponse = new PageResponse<>();
        pageResponse.setData(result);
        pageResponse.setPage(dbList.getNumber()+1);
        pageResponse.setHasNext(dbList.hasNext());
        pageResponse.setTotalElements(dbList.getTotalElements());
        pageResponse.setTotalPages(dbList.getTotalPages());
        pageResponse.setHasPrevious(dbList.hasPrevious());
        pageResponse.setCounts(countDto);

        log.info("Get All Clients Method Ended");
        BaseResponse<PageResponse<List<ClientDto>,CountDto>> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,pageResponse);

        return ResponseEntity.ok(response);
    }

    private ClientDto extractClientDto(Client dbClient){
        ClientDto clientDto = new ClientDto();
        clientDto.setId(dbClient.getId());
        clientDto.setClientName(dbClient.getClientName());
        clientDto.setEmail(dbClient.getEmail());
        clientDto.setAddress(dbClient.getAddress());
        clientDto.setCity(dbClient.getCity());
        clientDto.setState(dbClient.getState());
        clientDto.setLogoUrl(dbClient.getLogoUrl());
        clientDto.setPhoneNumber(dbClient.getPhoneNumber());
        clientDto.setCountry(dbClient.getCountry());
        clientDto.setAlternatePhoneNumber(dbClient.getAlternatePhoneNumber());
        clientDto.setCreatedAt(dbClient.getCreatedAt());
        clientDto.setTaxId(dbClient.getTaxId());
        clientDto.setBusinessName(dbClient.getBusinessName());
        clientDto.setClientTypeId(dbClient.getClientTypeId().getValue());
        clientDto.setStatus(dbClient.getStatus().toString());
        clientDto.setTaxId(dbClient.getTaxId());
        clientDto.setBusinessRegistrationNumber(dbClient.getBusinessRegistrationNumber());
        clientDto.setPostalCode(dbClient.getPostalCode());
        clientDto.setUpdatedAt(dbClient.getUpdatedAt());
        clientDto.setUpdatedBy(dbClient.getUpdatedBy());
        clientDto.setCreatedBy(dbClient.getCreatedBy());

        return clientDto;
    }

    @Override
    public ResponseEntity<@NonNull BaseResponse<String>>  deleteClient(Long id) {

        log.info("Delete Client Method Started");

        if(id==null){
            log.error("Client Id must not be null");
            throw new NullCheckException("Client Id must not be null");
        }

        Client dbClient = clientRepository.findByIdAndIsDeletedFalse(id).orElseThrow(()->new IdNotFoundException("Client Id : "+id+" not found"));
        dbClient.setIsDeleted(true);
        clientRepository.save(dbClient);

        log.info("Client Id : {} deleted", id);

        BaseResponse<String> response = new BaseResponse<>(CommonConstants.STATUS_SUCCESS,CommonConstants.SUCCESS,CommonConstants.CLIENT+id+CommonConstants.DELETED);
        return ResponseEntity.ok(response);

    }
}
