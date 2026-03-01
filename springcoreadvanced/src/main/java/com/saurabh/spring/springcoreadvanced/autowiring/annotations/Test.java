package com.saurabh.spring.springcoreadvanced.autowiring.annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/autowiring/annotations/autowiringannotationsconfig.xml");
		Employee employee = (Employee) context.getBean("employeeBean");
		System.out.println("Employee: " + employee);
		System.out.println("Employee hashCode: " + employee.hashCode());
		Employee employee2 = (Employee) context.getBean("employeeBean");
		System.out.println("Employee hashCode: " + employee2.hashCode());
	}

}
