package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.service.AbstractPaymentService;
import com.coherent.kyntra_auth_service.util.PaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentServiceImpl extends AbstractPaymentService {
    @Override
    public PaymentGateway getGateway() {
        return PaymentGateway.PAYPAL;
    }

    @Override
    public String createOrder(long amount) throws NullPointerException {
        return "paypal payment created for amount "+amount;
    }
}
