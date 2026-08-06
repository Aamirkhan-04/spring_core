package com.springcore.setterinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    @SuppressWarnings("resource")
	public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
       
        ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/setterinjection/config.xml");
        Student student1= (Student) context.getBean("student1",Student.class);
        System.out.println(student1);
    }
}
