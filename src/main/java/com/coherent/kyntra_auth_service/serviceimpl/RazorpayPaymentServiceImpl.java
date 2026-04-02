package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.service.AbstractPaymentService;
import com.coherent.kyntra_auth_service.util.PaymentGateway;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class RazorpayPaymentServiceImpl extends AbstractPaymentService {

    private final RazorpayClient razorpayClient;

    public RazorpayPaymentServiceImpl(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }
    @Override
    public PaymentGateway getGateway() {
        return PaymentGateway.RAZORPAY;
    }

    @Override
    public String createOrder(long amount) throws RazorpayException {

        JSONObject request = new JSONObject();
        request.put("amount", amount * 100);
        request.put("currency", "INR");
        request.put("receipt", "txn_" + System.currentTimeMillis());

        Order order= razorpayClient.orders.create(request);

        return order.toString();
    }
}
