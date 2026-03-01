package com.saurabh.spring.springcore.properties;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/properties/propertiesconfig.xml");
		CountriesAndLanguages countriesAndLanguages = (CountriesAndLanguages) context.getBean("contriesAndLangs");
		System.out.println("CountriesAndLanguages: " + countriesAndLanguages);
		System.out.println("Type of Property: " + countriesAndLanguages.getCountryAndLangs().getClass());
		context.close();
	}

}
