package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.ClientDto;
import com.coherent.kyntra_auth_service.dto.ClientSignUpDto;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;

import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.AuthService;
import com.coherent.kyntra_auth_service.serviceimpl.ClientServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NonNull;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ClientController {

    private final ClientServiceImpl clientService;
    private final AuthService authService;
    private  final ObjectMapper objectMapper;
    public ClientController(ClientServiceImpl clientService, AuthService authService, ObjectMapper objectMapper) {
        this.clientService = clientService;
        this.authService = authService;
        this.objectMapper = objectMapper;
    }

    @PostMapping(value = "/clients",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<@NonNull BaseResponse<String>> createClient(@RequestParam MultipartFile files,
                                                                      @RequestParam("data") String data) throws IOException {
        ClientDto clientDto = objectMapper.readValue(data,ClientDto.class);
        return clientService.createClient(clientDto,files);

    }

    @PutMapping("/clients")
    public ResponseEntity<@NonNull BaseResponse<String>>updateClient(@RequestPart("files")Map<String,MultipartFile> files,
                                                                     @RequestPart("data")ClientDto clientDto) throws IOException {

        return  clientService.updateClient(clientDto,files);
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<@NonNull BaseResponse<ClientDto>>getClient(@PathVariable("id")Long id ){

        return clientService.getClient(id);
    }

    @GetMapping("/clients")
    public ResponseEntity<@NonNull BaseResponse<PageResponse<List<ClientDto>, CountDto>>> getAllClient(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                                       @RequestParam(value = "size",defaultValue = "5")int size,
                                                                                                       @RequestParam(value = "search",defaultValue = "",required = false)String search){
        return  clientService.getAllClient(page, size ,search);
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<@NonNull BaseResponse<String>>deleteClient(@PathVariable("id")Long id ){

        return clientService.deleteClient(id);
    }

    @PostMapping("/v1/clients/signup")
    public BaseResponse<String>  clientSignUp(@RequestBody ClientSignUpDto clientSignUpDto){

        return authService.clientSignUp(clientSignUpDto);
    }

}

