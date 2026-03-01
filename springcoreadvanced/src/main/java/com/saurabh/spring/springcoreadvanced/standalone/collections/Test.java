package com.saurabh.spring.springcoreadvanced.standalone.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcoreadvanced/standalone/collections/collectionsconfig.xml");
		ProductsList productsList = (ProductsList) context.getBean("productsListBean");
		System.out.println("ProductsList: " + productsList);
		System.out.println("productNames: " + productsList.getProductNames());
		System.out.println("Type of productNames: " + productsList.getProductNames().getClass());
	}

}
