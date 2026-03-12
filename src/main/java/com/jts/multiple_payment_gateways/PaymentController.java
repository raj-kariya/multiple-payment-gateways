package com.jts.multiple_payment_gateways;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/pay")
public class PaymentController {
    @Autowired
    private GatewayRegistry registry;

    @PostMapping
	public ResponseEntity<String> makePayment(@RequestParam double amount, @RequestParam String gateway) {
		try {
			PaymentGateway paymentGateway = registry.getGateway(gateway);
			String result = paymentGateway.processPayment(amount);
			return ResponseEntity.ok(result);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		}
	}

	@GetMapping("/list")
	public ResponseEntity<Set<String>> listGateways() {
		return ResponseEntity.ok(registry.availableGateways());
	}
}
