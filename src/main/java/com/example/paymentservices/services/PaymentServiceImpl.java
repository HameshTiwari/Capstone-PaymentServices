package com.example.paymentservices.services;

import com.example.paymentservices.paymentgateways.PaymentGateway;
import com.stripe.exception.StripeException;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    private PaymentGateway paymentGateway;
    public PaymentServiceImpl(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @Override
    public String generatePaymentLink(Long orderId) throws StripeException {
        //to do -- implement order service call to get order details

        // todo - call to payment Gateway to generate payment link

        return paymentGateway.generatePaymentLink(orderId);
    }
}
