package com.saurabh.spring.springcore.reftypes.assignment;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/reftypes/assignment/reftypesassignmentconfig.xml");
		ShoppingCart shoppingCart = (ShoppingCart) context.getBean("shoppingcart");
		System.out.println("ShoppingCart: " + shoppingCart);
		System.out.println("Type of Reference: " + shoppingCart.getItems().getClass());
		context.close();
	}

}
