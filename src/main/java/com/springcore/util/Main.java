package com.springcore.util;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/util/utilcfg.xml");
		String country=context.getBean("country",String.class);
		  System.out.println(country);
	}
}
