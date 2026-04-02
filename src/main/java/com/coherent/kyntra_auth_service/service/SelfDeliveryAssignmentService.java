package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetSelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.SelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SelfDeliveryAssignmentService {
    ResponseEntity<CommonResponse> updateSelfDeliveryAssignment(SelfDeliveryAssignmentDto selfDeliveryAssignmentDto);

    BaseResponse<GetSelfDeliveryAssignmentDto> getSelfDeliveryAssignment(Long id);

    BaseResponse<PageResponse<List<GetSelfDeliveryAssignmentDto>, CountDto>> getAllSelfDeliveryAssignment(Integer pageNumber, Integer pageSize, String search);

    ResponseEntity<CommonResponse> deleteSelfDeliveryAssignment(Long id);
}
