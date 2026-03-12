package com.jts.multiple_payment_gateways;

import org.springframework.stereotype.Component;

@Component
@GatewayCode("razorpay")
public class RazorpayGateway implements PaymentGateway{
    public String processPayment(double amount){
        return "Paid $" + amount + " using Razorpay";
    }
}
