package com.saurabh.spring.springaop.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.saurabh.spring.springaop.ProductService;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {

		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springaop/test/aspectsconfig.xml");
		ProductService productService = (ProductService) context.getBean("productServiceBean");
		System.out.println(productService.multiply(4, 5));

	}

}
