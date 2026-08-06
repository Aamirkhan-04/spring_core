package com.springcore.autowire;

public class Employee {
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
