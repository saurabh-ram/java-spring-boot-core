package com.saurabh.spring.springcore.constructorinjection.ambiguity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/constructorinjection/ambiguity/ambiguityconfig.xml");
		Addition addition = (Addition) context.getBean("additionBean");
		System.out.println("Addition: " + addition);
	}

}
