package com.coherent.kyntra_auth_service.response;

import com.coherent.kyntra_auth_service.dto.GetTenantDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GetTenantResponse {

   private List<GetTenantDto> getTenantDtoList;

}
