package com.saurabh.spring.springcoreadvanced.injecting.interfaces;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/injecting/interfaces/injectinginterfacesconfig.xml");
		OrderBO bo = (OrderBO) context.getBean("boBean");
		bo.placeOrder();
	}

}
