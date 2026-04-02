package com.coherent.kyntra_auth_service.dto;

public interface ClientSubscription {

    Integer getSubscriptionPlanId();

    String getFeatureLimitValue();

    Integer getClientId();

    Integer getFeatureFlagId();




}
