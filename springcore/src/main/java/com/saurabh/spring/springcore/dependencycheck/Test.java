package com.saurabh.spring.springcore.dependencycheck;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/dependencycheck/dependencycheckconfig.xml");
		Prescription prescription = (Prescription) context.getBean("prescriptionBean");
		System.out.println("Prescription: " + prescription);
		context.close();
	}

}
