package com.saurabh.spring.springcore.set;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/set/setconfig.xml");
		CarDealer carDealer = (CarDealer) context.getBean("cardealer");
		System.out.println("Car Dealer Name: " + carDealer.getName());
		System.out.println("Car Models: " + carDealer.getModels());
		System.out.println("Type of Set: " + carDealer.getModels().getClass());
		context.close();
	}

}
