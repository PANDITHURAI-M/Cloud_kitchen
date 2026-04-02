package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.util.PaymentGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class PaymentGatewayConfig {


    @Value("${payment.gateways.enabled}")
    private String enabledGateways;

    public Set<PaymentGateway> getEnabledGateways() {
        return Arrays.stream(enabledGateways.split(","))
                .map(String::trim)
                .map(PaymentGateway::valueOf)
                .collect(Collectors.toSet());
    }
}


