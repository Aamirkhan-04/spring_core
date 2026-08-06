package com.springcore.singletontoprototype;

import org.springframework.stereotype.Component;

@Component
public class Car {
	public Car() {
		System.out.println("Car Object Created");
	}
	public void drive() {
		System.out.println("car is running");
	}
}