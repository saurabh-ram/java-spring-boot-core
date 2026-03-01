package com.saurabh.spring.springcoreadvanced.propertyplaceholder;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/propertyplaceholder/propertyplaceholderconfig.xml");
		MyDAO myDAO = (MyDAO) context.getBean("myDao");
		System.out.println("MyDAO: " + myDAO);
		context.close();
	}
}
