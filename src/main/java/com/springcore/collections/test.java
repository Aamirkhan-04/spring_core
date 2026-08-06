package com.springcore.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
	ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/collections/collectionconfig.xml");
	
	Employee emp1 = context.getBean("Employee1",Employee.class);
	System.out.println(emp1.getName());
	System.out.println(emp1.getPhones());
	System.out.println(emp1.getAddresses());
	System.out.println(emp1.getCourses());
	System.out.println(emp1.getProps());
	System.out.println(emp1.getPhones().getClass().getName());
	
	}
}
