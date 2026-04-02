package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetSelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.SelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SelfDeliveryAssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("apis")
public class SelfDeliveryAssignmentController {

    private final SelfDeliveryAssignmentService selfDeliveryAssignmentService;

    public SelfDeliveryAssignmentController(SelfDeliveryAssignmentService selfDeliveryAssignmentService) {
        this.selfDeliveryAssignmentService = selfDeliveryAssignmentService;
    }

    @PutMapping("/selfDeliveryAssignment")
    public ResponseEntity<CommonResponse> updateSelfDeliveryAssignment(@RequestBody SelfDeliveryAssignmentDto selfDeliveryAssignmentDto){

        return selfDeliveryAssignmentService.updateSelfDeliveryAssignment(selfDeliveryAssignmentDto);
    }

    @GetMapping("/selfDeliveryAssignment/{id}")
    public BaseResponse<GetSelfDeliveryAssignmentDto> getSelfDeliveryAssignment(@PathVariable("id") Long id ){

        return selfDeliveryAssignmentService.getSelfDeliveryAssignment(id);
    }

    @GetMapping("/selfDeliveryAssignment")
    public BaseResponse<PageResponse<List<GetSelfDeliveryAssignmentDto>, CountDto>>  getAllSelfDeliveryAssignment(@RequestParam Integer pageNumber,
                                                                                                                  @RequestParam Integer pageSize,
                                                                                                                  @RequestParam(required = false) String search){

        return selfDeliveryAssignmentService.getAllSelfDeliveryAssignment(pageNumber,pageSize,search);
    }

    @DeleteMapping("/selfDeliveryAssignment/{id}")
    public ResponseEntity<CommonResponse> deleteSelfDeliveryAssignment(@PathVariable("id") Long id ){

        return selfDeliveryAssignmentService.deleteSelfDeliveryAssignment(id);
    }
}
