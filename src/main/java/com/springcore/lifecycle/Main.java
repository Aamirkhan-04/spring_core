package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifecycle/lifecfg.xml");
		
		context.registerShutdownHook();
//		Mango bean = context.getBean("m1", Mango.class);
//		System.out.println(bean);
//		System.out.println("+++++++++++++++++++++++");
//		Pepsi bean2 = context.getBean("p1", Pepsi.class);
//		System.out.println(bean2);
		
		Example exp = context.getBean("exp",Example.class);
		System.out.println(exp);
	}

}
