package com.springcore.lookupxml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
	ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/lookupxml/lookupcfg.xml");
	
	Car car=context.getBean("car",Car.class);
	car.showEngine();
	car.showEngine();
	car.showEngine();
	}
}
