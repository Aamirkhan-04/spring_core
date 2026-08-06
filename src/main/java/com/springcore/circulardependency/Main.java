package com.springcore.circulardependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/circulardependency/circularcfg.xml");
		Student student=context.getBean("student",Student.class);
		Teacher teacher=context.getBean("teacher",Teacher.class);
		student.show();
		teacher.Show();
	}
}
