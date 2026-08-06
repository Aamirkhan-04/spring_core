package com.springcore.prototypetosingleton;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class Car1 {
	
	@Lookup
	public Engine1 getEngine1() {
		return null;
	}
	 public Car1() {
		 System.out.println("Car1 object created");
	 }
	 public void drive() {
		getEngine1().start();
	 }
}
