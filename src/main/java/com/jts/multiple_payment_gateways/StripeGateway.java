package com.jts.multiple_payment_gateways;

import org.springframework.stereotype.Component;

@Component
@GatewayCode("stripe")
public class StripeGateway implements PaymentGateway{
    public String processPayment(double amount){
        return "Paid $" + amount + " using Stripe";
    }
}
