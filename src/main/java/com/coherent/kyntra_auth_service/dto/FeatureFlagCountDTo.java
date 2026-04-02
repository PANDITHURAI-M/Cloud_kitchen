package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FeatureFlagCountDTo {

    private long totalCount;
    private long activeCount;
    private long inActiveCount;
    private long particularCount;
}
