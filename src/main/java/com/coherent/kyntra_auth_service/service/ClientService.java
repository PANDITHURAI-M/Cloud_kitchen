package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.ClientDto;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Repository
public interface ClientService  {

    ResponseEntity<@NonNull BaseResponse<String>> createClient(ClientDto clientDto,MultipartFile files) throws IOException;

    ResponseEntity<@NonNull BaseResponse<String>> updateClient(ClientDto clientDto,Map<String,MultipartFile> files) throws IOException;

    ResponseEntity<@NonNull BaseResponse<ClientDto>>  getClient(Long clientId);

    ResponseEntity<@NonNull BaseResponse<PageResponse<List<ClientDto>, CountDto>>>  getAllClient(int page, int size, String search);

    ResponseEntity<@NonNull BaseResponse<String>>  deleteClient(Long id);

}
