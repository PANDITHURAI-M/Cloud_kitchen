package com.coherent.kyntra_auth_service.dto;

import com.coherent.kyntra_auth_service.util.PaymentGateway;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    private long amount;
    private PaymentGateway paymentGateway;
}
