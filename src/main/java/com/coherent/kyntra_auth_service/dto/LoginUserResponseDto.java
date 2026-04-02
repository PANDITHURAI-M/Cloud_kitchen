package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class LoginUserResponseDto {

    private Long id;
    private String name;
    private String email;
    private SubscriptionPlanDto subscriptionPlansDto;
    private List<ModulesDto> modulesDto;
    private List<UserRoleResponseDto> roles;
}
