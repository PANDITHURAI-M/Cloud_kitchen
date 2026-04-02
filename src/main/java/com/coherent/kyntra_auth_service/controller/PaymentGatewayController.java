package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.config.PaymentServiceResolver;
import com.coherent.kyntra_auth_service.dto.PaymentRequest;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.service.AbstractPaymentService;
import com.coherent.kyntra_auth_service.util.PaymentGateway;
import com.razorpay.RazorpayException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/payment/1")
public class PaymentGatewayController {

    private final PaymentServiceResolver paymentServiceResolver;


    public PaymentGatewayController(PaymentServiceResolver paymentServiceResolver) {
        this.paymentServiceResolver = paymentServiceResolver;
    }

    @GetMapping("/gateways")
    public Set<PaymentGateway> gatewaySet(){
        return paymentServiceResolver.enabledGateways();
    }

    @PostMapping("/create-order")
    public ResponseEntity<Object> createOrder(@RequestBody PaymentRequest request)
            throws CustomException, RazorpayException {

        AbstractPaymentService service =
                paymentServiceResolver.resolve(request.getPaymentGateway());

        return ResponseEntity.ok(
                service.createOrder(request.getAmount())
        );
    }
}
