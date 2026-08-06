package com.springcore.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Employee {
	@Autowired
	@Qualifier("Address1")
	private Address address;
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		System.out.println("Setting value using setter method");
		this.address=address;
	}

	public Employee() {
		
	}
	
	public Employee(Address address) {
		System.out.println("Setting value using constructor");
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [address=" + address + "]";
	}
}
