package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.FeatureFlagDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.service.FeatureFlagService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class
FeatureFlagsController {

    private final FeatureFlagService featureFlagService;

    public FeatureFlagsController(FeatureFlagService featureFlagService) {
        this.featureFlagService = featureFlagService;
    }

    @PostMapping("/featureflag")
    public ResponseEntity<@NonNull BaseResponse<String>>createFeatureFlag(@RequestBody FeatureFlagDto featureFlagsDto){

        return featureFlagService.createFeatureFlag(featureFlagsDto);


    }

    @PutMapping("/featureflag")
    public ResponseEntity<@NonNull BaseResponse<String>> updateFeatureFlag(@RequestBody FeatureFlagDto featureFlagsDto){

        return featureFlagService.updateFeatureFlags(featureFlagsDto);

    }

    @GetMapping("/featureflag/{id}")
    public ResponseEntity<@NonNull BaseResponse<FeatureFlagDto>> getFeatureFlag(@PathVariable("id")Long id){

        return featureFlagService.getFeatureFlags(id);

    }

    @GetMapping("/featureflag")
    public ResponseEntity<BaseResponse<List<FeatureFlagDto>>> getAllFeatureFlag(){

        return featureFlagService.getAllFeatures();

    }

    @DeleteMapping("/featureflag/{id}")
    public ResponseEntity<@NonNull BaseResponse<String>> deleteFeatureFlag(@PathVariable("id")Long id){

        return  featureFlagService.deleteFeatureFlags(id);


    }
}
