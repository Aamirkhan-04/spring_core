package com.springcore.singletontoprototype;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Engine {
	
	//@Autowired
	@Lookup
	public Car getCar() {
		return null;
	}
	
	public Engine() {
		System.out.println("Engine Onject Created");
	}
	public void start() {
		System.out.println("Engine started");
		getCar().drive();
	}
}