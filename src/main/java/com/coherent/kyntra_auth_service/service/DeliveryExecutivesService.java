package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.GetDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.UpdateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DeliveryExecutivesService {
    ResponseEntity<CommonResponse> createDeliveryExecutives(CreateDeliveryExecutivesDto createDeliveryExecutivesDto);


    ResponseEntity<CommonResponse> updateDeliveryExecutives(UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto);

    BaseResponse<GetDeliveryExecutivesDto> getDeliveryExecutives(Long id);

    BaseResponse<PageResponse<List<GetDeliveryExecutivesDto>, CountDto>> getAllDeliveryExecutives(Integer pageNumber , Integer pageSize, String search);

    ResponseEntity<CommonResponse> deleteDeliveryExecutives(Long id);
}
