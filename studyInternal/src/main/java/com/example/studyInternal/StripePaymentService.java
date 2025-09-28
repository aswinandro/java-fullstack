package com.example.studyInternal;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.*;
// import org.springframework.web.bind.annotation.RestController;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "stripe")
// @Service
// @RestController
// @Repository

public class StripePaymentService implements PaymentService{

    @Override
    public String pay() {
        String payment = "Stripe Payment";
        System.out.println("Payment Initiated: " + payment);
        return payment;
    }
}
