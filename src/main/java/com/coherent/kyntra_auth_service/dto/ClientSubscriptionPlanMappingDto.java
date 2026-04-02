package com.coherent.kyntra_auth_service.dto;

import com.coherent.kyntra_auth_service.util.Status;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ClientSubscriptionPlanMappingDto {

    private Long id;

    private Long clientId;

    private Long subscriptionPlanId;

    private Status status;

    private LocalDateTime subscriptionStartDate;

    private LocalDateTime subscriptionEndDate;

}
