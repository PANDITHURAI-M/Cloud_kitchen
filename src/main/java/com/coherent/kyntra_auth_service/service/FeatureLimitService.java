package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.model.SubscriptionFeatureMapping;
import com.coherent.kyntra_auth_service.util.FeatureCheckResult;

public interface FeatureLimitService {

    FeatureCheckResult checkFeature(Long clientId);

    boolean checkLimit(Long clientId, SubscriptionFeatureMapping mapping);

    int countUsage(Long clientId);

}
