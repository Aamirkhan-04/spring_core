package com.springcore.spel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {

	@SuppressWarnings("resource")
	public static void main(String[] args) {

		ApplicationContext context=
				new AnnotationConfigApplicationContext(AppCinfig.class);
		Demo d =context.getBean("demo",Demo.class);
		System.out.println(d);
		
	}

}
