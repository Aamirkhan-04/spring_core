package com.springcore.refrence;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
@SuppressWarnings("resource")
public static void main(String[] args) {
	ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/refrence/refcfg.xml");
	A temp=context.getBean("aref",A.class);
	System.out.println(temp.getX());
	System.out.println(temp.getObj().getY());
	System.out.println(temp);
}
}
