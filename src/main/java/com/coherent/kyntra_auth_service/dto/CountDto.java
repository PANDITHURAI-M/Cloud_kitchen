package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountDto {

    private Long totalCount ;
    private Long activeCount;
    private Long inActiveCount;
}
