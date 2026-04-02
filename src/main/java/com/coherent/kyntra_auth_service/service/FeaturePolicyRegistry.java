package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;

public interface FeaturePolicyRegistry {

    public FeaturePolicyHandler getHandler(String featureCode);
}
