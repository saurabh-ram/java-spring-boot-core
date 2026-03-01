package com.saurabh.spring.springcoreadvanced.stereotype.annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/stereotype/annotations/stereotypeannotationsconfig.xml");
		Instructor instructor = (Instructor) context.getBean("instructor");
//		Instructor instructor = (Instructor) context.getBean("instructorBean");
		System.out.println("Instructor: " + instructor);
		System.out.println("Instructor hashcode: " + instructor.hashCode());
		Instructor instructor2 = (Instructor) context.getBean("instructor");
		System.out.println("Instructor hashcode: " + instructor2.hashCode());
	}

}
