package com.springcore.autowire.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/autowire/annotation/autocfg.xml");
		Employee emp = context.getBean("tempad",Employee.class);
		System.out.println(emp);
	}
}		
