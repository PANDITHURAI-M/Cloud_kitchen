package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AggregatorDeliveryAssignmentService {
    ResponseEntity<CommonResponse> updateAggregatorAssignment(UpdateAggregatorDeliveryAssignmentDto updateAggregatorDeliveryAssignmentDto);

    BaseResponse<GetAggregatorDeliveryAssignmentDto> getAggregatorAssignment(Long id);

    BaseResponse<PageResponse<List<GetAggregatorDeliveryAssignmentDto>, CountDto>> getAllAggregatorDeliveryAssignment(Integer pageSize, Integer pageNumber, String search);

    ResponseEntity<CommonResponse> deleteAggregatorDeliveryAssignment(Long id);
}
