package com.saurabh.spring.springcore.lc.annotations;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class Test {

	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/lc/annotations/lcannotationsconfig.xml");
		Patient patient = (Patient) context.getBean("patientBean");
		System.out.println("Patient: " + patient);
//		registerShutdownHook() tells the spring container that it needs to invoke the destroy method
		context.registerShutdownHook();
		context.close();
	}

}
