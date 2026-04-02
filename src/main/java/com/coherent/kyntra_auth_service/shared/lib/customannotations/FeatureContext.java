package com.coherent.kyntra_auth_service.shared.lib.customannotations;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FeatureContext {
    private Long clientId;
    private Long tenantId;
    private Long featureId;
    private String featureDataType;
    private String limitValue;
    private String periodType;
    private HttpServletRequest request;
    private HttpServletResponse response;
}
