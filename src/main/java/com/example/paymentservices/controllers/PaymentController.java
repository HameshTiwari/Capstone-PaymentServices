package com.example.paymentservices.controllers;

import com.example.paymentservices.services.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    //todo
    @PostMapping("/initiate")
    public String InitiatePayment(Long OrderID) throws StripeException {

        return  paymentService.generatePaymentLink(OrderID);
    }
}
