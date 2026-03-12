package com.jts.multiple_payment_gateways;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GatewayRegistry {

	private final Map<String, PaymentGateway> gatewayMap = new HashMap<>();

	@Autowired
	public GatewayRegistry(List<PaymentGateway> gateways) {
		for (PaymentGateway gateway : gateways) {
			GatewayCode annotation = gateway.getClass().getAnnotation(GatewayCode.class);
			if (annotation != null) {
				gatewayMap.put(annotation.value().toLowerCase(), gateway);
			}
		}
	}

	public PaymentGateway getGateway(String code) {
		PaymentGateway gateway = gatewayMap.get(code.toLowerCase());
		
		if (gateway == null) {
			throw new IllegalArgumentException("Unsupported gateway: " + code);
		}
		
		return gateway;
	}

	public Set<String> availableGateways() {
		return gatewayMap.keySet();
	}
}
