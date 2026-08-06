package com.springcore.qualifier;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("googlepay")
@Primary
public class GooglePay implements Payment{

	@Override
	public void pay() {
		System.out.println("Payment done using GooglePe");		
	}
}
