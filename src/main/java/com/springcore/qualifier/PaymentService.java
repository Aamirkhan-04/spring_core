package com.springcore.qualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

	@Autowired
	@Qualifier("phonepe")
	private Payment payment;
	
	public void paymentMethod() {
		payment.pay();
	}
}
