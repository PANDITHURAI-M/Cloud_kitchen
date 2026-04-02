package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatePartnersDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AggregatorPartnersService {
    ResponseEntity<CommonResponse> saveAggregatorPartners(CreateAggregatorPartnersDto createAggregatorPartnersDto);

    ResponseEntity<CommonResponse> updateAggregatorPartners(UpdateAggregatorPartnersDto updateAggregatorPartnersDto);

    BaseResponse<GetAggregatePartnersDto> getAggregatePartners(Long id);

    BaseResponse<PageResponse<List<GetAggregatePartnersDto>, CountDto>> getAllAggregatePartners(Integer pageNumber, Integer pageSize, String search);

    ResponseEntity<CommonResponse> deleteAggregatorPartners(Long id);
}
