package com.jts.multiple_payment_gateways;

public interface PaymentGateway {

    String processPayment(double amount);
}
