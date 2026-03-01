package com.saurabh.spring.springcoreadvanced.autowiring.assignment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/autowiring/assignment/autowiringassignmentconfig.xml");
		Customer customer = (Customer) context.getBean("customerBean");
		System.out.println("Customer: " + customer);
	}

}
