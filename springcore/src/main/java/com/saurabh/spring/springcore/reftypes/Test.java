package com.saurabh.spring.springcore.reftypes;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/reftypes/reftypesconfig.xml");
		Student student = (Student) context.getBean("student");
		System.out.println("Student: " + student);
		System.out.println("Type of Reference: " + student.getScores().getClass());
		context.close();
	}

}
