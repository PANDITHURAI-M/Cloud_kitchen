package com.coherent.kyntra_auth_service.dto;

import com.coherent.kyntra_auth_service.util.PeriodType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ClientFeatureUsageDto {

    private long usageId;

    private Long clientId;

    private Long featureFlagId;

    private int usageCount;

    private LocalDateTime lastResetAt;

    private PeriodType periodType;

    private LocalDateTime nextResetAt;
}
