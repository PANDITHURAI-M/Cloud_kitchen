package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.exception.NullCheckException;
import com.coherent.kyntra_auth_service.service.AbstractPaymentService;
import com.coherent.kyntra_auth_service.util.PaymentGateway;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class PaymentServiceResolver {
    private final List<AbstractPaymentService> services;
    private final PaymentGatewayConfig config;

    public PaymentServiceResolver(
            List<AbstractPaymentService> services,
            PaymentGatewayConfig config) {

        this.services = services;
        this.config = config;
    }

    public AbstractPaymentService resolve(PaymentGateway gateway) {

        if (!config.getEnabledGateways().contains(gateway)) {
            throw new NullCheckException("Gateway not enabled in this environment");
        }

        return services.stream()
                .filter(s -> s.getGateway() == gateway)
                .findFirst()
                .orElseThrow(() -> new NullCheckException("Gateway implementation not found"));
    }

    public Set<PaymentGateway> enabledGateways() {
        return config.getEnabledGateways();
    }
}
