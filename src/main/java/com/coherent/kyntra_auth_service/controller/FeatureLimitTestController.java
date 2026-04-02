package com.coherent.kyntra_auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FeatureLimitTestController {

    @GetMapping("/test")
    public String test(){
        return "Feature Limit Working";
    }
}
