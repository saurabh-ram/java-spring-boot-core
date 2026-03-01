package com.saurabh.spring.springcore.list;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/list/listconfig.xml");
		Hospital hospital = (Hospital) context.getBean("hospital");
		System.out.println("Hospital Name: " + hospital.getName());
		System.out.println("Hospital Departments: " + hospital.getDepartments());
		System.out.println("Type of List: " + hospital.getDepartments().getClass());
		context.close();
	}

}
