package com.springcore.primaryxml;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ClassPathXmlApplicationContext context =
			new ClassPathXmlApplicationContext("com/springcore/primaryxml/primarycfg.xml");
		Student st = context.getBean(Student.class);
		System.out.println(st);
	}
}
