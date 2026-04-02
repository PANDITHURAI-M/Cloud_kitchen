package com.coherent.kyntra_auth_service.controller;


import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.GetDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.dto.UpdateDeliveryExecutivesDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.DeliveryExecutivesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis")
public class DeliveryExecutivesController {


    private final DeliveryExecutivesService deliveryExecutivesService;

    public DeliveryExecutivesController(DeliveryExecutivesService deliveryExecutivesService) {
        this.deliveryExecutivesService = deliveryExecutivesService;
    }

    @PostMapping("/deliveryExecutives")
    public ResponseEntity<CommonResponse> createDeliveryExecutives(@RequestBody CreateDeliveryExecutivesDto createDeliveryExecutivesDto){

        return  deliveryExecutivesService.createDeliveryExecutives(createDeliveryExecutivesDto);
    }

    @PutMapping("/deliveryExecutives")
    public ResponseEntity<CommonResponse> updateDeliveryExecutives(@RequestBody UpdateDeliveryExecutivesDto updateDeliveryExecutivesDto){

        return deliveryExecutivesService.updateDeliveryExecutives(updateDeliveryExecutivesDto);
    }

    @GetMapping("/deliveryExecutives/{id}")
    public BaseResponse<GetDeliveryExecutivesDto> getDeliveryExecutives(@PathVariable("id") Long id){

        return deliveryExecutivesService.getDeliveryExecutives(id);
    }

    @GetMapping("/deliveryExecutives")
    public BaseResponse<PageResponse<List<GetDeliveryExecutivesDto>, CountDto>> getAllDeliveryExecutives(@RequestParam Integer pageNumber,
                                                                                                         @RequestParam Integer pageSize,
                                                                                                         @RequestParam(required = false) String search){
        return deliveryExecutivesService.getAllDeliveryExecutives(pageNumber,pageSize , search);
    }

    @DeleteMapping("/deliveryExecutives/{id}")
    public ResponseEntity<CommonResponse> deleteDeliveryExecutives(@PathVariable("id") Long id){
        return deliveryExecutivesService.deleteDeliveryExecutives(id);
    }

}
