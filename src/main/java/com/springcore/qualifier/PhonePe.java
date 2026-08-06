package com.springcore.qualifier;

import org.springframework.stereotype.Component;

@Component("phonepe")
public class PhonePe implements Payment{
     @Override
	public void pay() {
		System.out.println("Payment done using PhonePe");
		
	}

	
}
