package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.AggregatorDeliveryAssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis")
public class AggregatorDeliveryAssignmentController {

    private final AggregatorDeliveryAssignmentService aggregatorDeliveryAssignmentService;

    public AggregatorDeliveryAssignmentController(AggregatorDeliveryAssignmentService aggregatorDeliveryAssignmentService) {
        this.aggregatorDeliveryAssignmentService = aggregatorDeliveryAssignmentService;
    }

    @PutMapping("/aggregatorDeliveryAssignment")
    public ResponseEntity<CommonResponse> updateAggregatorAssignment(@RequestBody UpdateAggregatorDeliveryAssignmentDto updateAggregatorDeliveryAssignmentDto){

        return aggregatorDeliveryAssignmentService.updateAggregatorAssignment(updateAggregatorDeliveryAssignmentDto);
    }

    @GetMapping("/aggregatorDeliveryAssignment/{id}")
    public BaseResponse<GetAggregatorDeliveryAssignmentDto> getAggregatorAssignment(@PathVariable("id")Long id){

        return  aggregatorDeliveryAssignmentService.getAggregatorAssignment(id);
    }

    @GetMapping("/aggregatorDeliveryAssignment")
    public BaseResponse<PageResponse<List<GetAggregatorDeliveryAssignmentDto>, CountDto>> getAllAggregatorDeliveryAssignment(@RequestParam Integer pageNumber,
                                                                                                                             @RequestParam Integer  pageSize ,
                                                                                                                             @RequestParam(required = false) String search){

        return aggregatorDeliveryAssignmentService.getAllAggregatorDeliveryAssignment(pageNumber,pageSize,search);
    }

    @DeleteMapping("/aggregatorDeliveryAssignment/{id}")
    public ResponseEntity<CommonResponse> deleteAggregatorDeliveryAssignment(@PathVariable("id") Long id){

        return aggregatorDeliveryAssignmentService.deleteAggregatorDeliveryAssignment(id);
    }
}
