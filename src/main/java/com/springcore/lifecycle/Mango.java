package com.springcore.lifecycle;

public class Mango {
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		System.out.println("Settig property");
		this.price = price;
	}

	public Mango() {
		
	}

	@Override
	public String toString() {
		return "Mango [price=" + price + "]";
	}
	public void init() {
		System.out.println("Inside init method");
	}
	
	public void destroy() {
		System.out.println("Inside destroy method");
	}
	
}
