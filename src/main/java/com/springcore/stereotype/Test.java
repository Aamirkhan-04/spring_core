package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {

	public static void main(String[] args) {
	@SuppressWarnings("resource")
	ApplicationContext context=new AnnotationConfigApplicationContext(Appconfig.class);
	
	Student student = context.getBean("student",Student.class);
	System.out.println(student);
	}

}
