package com.saurabh.spring.springjdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springjdbc/springjdbcconfig.xml");
		JdbcTemplate jdbcTemplate = (JdbcTemplate) context.getBean("jdbcTemplaateBean");
		String sql = "INSERT INTO EMPLOYEE VALUES(?,?,?);";
		int result = jdbcTemplate.update(sql, 1 , "Eren", "Yeager");
		System.out.println("Number of records inserted is/are: " + result);
	}

}
