package com.springcore.lookupxml;

public abstract class Car {
	
public abstract Engine getEngine();

public void showEngine() {
	System.out.println(getEngine());
}
}
