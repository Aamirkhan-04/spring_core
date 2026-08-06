package com.springcore.javaconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMain {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ApplicationContext context=
				new AnnotationConfigApplicationContext(AppConfig.class);
		Student std = context.getBean(Student.class);
		System.out.println(std);
		std.study();	
	}
}
