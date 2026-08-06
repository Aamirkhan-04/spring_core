package com.springcore.prototypetosingleton;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PrototypeToSingleton {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
	ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
	Car1 car1=context.getBean(Car1.class);
	car1.drive();
	car1.drive();
	car1.drive();
	}
}
