package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatePartnersDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorPartnersDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.AggregatorPartnersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis")
public class AggregatorPartnersController {

    private final AggregatorPartnersService aggregatorPartnersService;

    public AggregatorPartnersController(AggregatorPartnersService aggregatorPartnersService) {
        this.aggregatorPartnersService = aggregatorPartnersService;
    }

    @PostMapping("/aggregatorPartners")
    public ResponseEntity<CommonResponse> saveAggregatorPartners(@RequestBody CreateAggregatorPartnersDto createAggregatorPartnersDto){

        return aggregatorPartnersService.saveAggregatorPartners(createAggregatorPartnersDto);
    }

    @PutMapping("/aggregatorPartners")
    public ResponseEntity<CommonResponse> updateAggregatorPartners(@RequestBody UpdateAggregatorPartnersDto updateAggregatorPartnersDto ){

        return aggregatorPartnersService.updateAggregatorPartners(updateAggregatorPartnersDto);
    }

    @GetMapping("/aggregatorPartners/{id}")
    public BaseResponse<GetAggregatePartnersDto> getAggregatePartners(@PathVariable Long id){

        return aggregatorPartnersService.getAggregatePartners(id);
    }

    @GetMapping("/aggregatorPartners")
    public BaseResponse<PageResponse<List<GetAggregatePartnersDto>, CountDto>> getAllAggregatePartners(@RequestParam Integer pageNumber,
                                                                                                       @RequestParam Integer  pageSize ,
                                                                                                       @RequestParam(required = false) String search) {
        return aggregatorPartnersService.getAllAggregatePartners(pageNumber,pageSize,search);
    }

    @DeleteMapping("/aggregatorPartners/{id}")
    public ResponseEntity<CommonResponse> deleteAggregatorPartners(@PathVariable Long id){

        return aggregatorPartnersService.deleteAggregatorPartners(id);
    }

}
