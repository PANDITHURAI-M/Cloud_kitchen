package com.coherent.kyntra_auth_service.service;

import com.coherent.kyntra_auth_service.util.PaymentGateway;
import com.razorpay.RazorpayException;
import org.springframework.stereotype.Service;

@Service
public abstract class AbstractPaymentService {

    public abstract PaymentGateway getGateway();

    public abstract String createOrder(long  amount) throws  RazorpayException;
}
