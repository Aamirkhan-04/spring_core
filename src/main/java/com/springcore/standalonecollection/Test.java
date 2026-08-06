package com.springcore.standalonecollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/standalonecollection/stantalonecfg.xml");
		Person person=context.getBean("person1",Person.class);
		System.out.println(person.getFreainds());
		System.out.println(person.getFreainds().getClass().getName());
		System.out.println("_________________________________________");
		System.out.println(person.getFeestructure());
		System.out.println(person.getFeestructure().getClass().getName());
		System.out.println("_________________________________________");
		System.out.println(person.getProperties());
	}
}
