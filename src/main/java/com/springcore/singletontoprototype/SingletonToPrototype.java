package com.springcore.singletontoprototype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SingletonToPrototype {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Engine e = context.getBean(Engine.class);
		Engine e2=context.getBean(Engine.class);
		e.start();
		e2.start();
	}
}

