package com.saurabh.spring.springcore.dependencycheckandscope;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/dependencycheckandscope/dependencycheckandscopeconfig.xml");
		University university = (University) context.getBean("universityBean");
		System.out.println("University: " + university);
		System.out.println("University hascode: " + university.hashCode());
		University university2 = (University) context.getBean("universityBean");
		System.out.println("University hascode: " + university2.hashCode());
		context.close();
	}

}
