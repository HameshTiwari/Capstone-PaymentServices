package com.example.paymentservices.paymentgateways;

import com.stripe.exception.StripeException;

public interface PaymentGateway {
    String generatePaymentLink(Long orderId) throws StripeException;
}
