package com.springcore.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
	ApplicationContext	 context=new ClassPathXmlApplicationContext("com/springcore/autowire/autocfg.xml");
		Employee emp = context.getBean("emp1",Employee.class);
		System.out.println(emp);
	}
}		
