package com.saurabh.spring.springjdbc.employee.test;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.saurabh.spring.springjdbc.employee.dao.impl.EmployeeDaoImpl;
import com.saurabh.spring.springjdbc.employee.dto.Employee;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springjdbc/employee/test/employeeconfig.xml");
		EmployeeDaoImpl employeeDaoImpl = (EmployeeDaoImpl) context.getBean("employeeDaoBean");
//		Employee employee = new Employee();
//		employee.setId(2);
//		employee.setFirstName("Mikasa");
//		employee.setLastName("Ackerman");
//		employee.setId(3);
//		employee.setFirstName("Armin");
//		employee.setLastName("Arlert");
//		int result = employeeDaoImpl.create(employee);
//		System.out.println("Number of records inserted is/are: " + result);
//		employee.setId(2);
//		employee.setFirstName("Levi");
//		employee.setLastName("Ackerman");
//		int result = employeeDaoImpl.update(employee);
//		System.out.println("Number of records updated is/are: " + result);
//		int result = employeeDaoImpl.delete(3);
//		System.out.println("Number of records deleted is/are: " + result);
//		Employee employee2 = employeeDaoImpl.read(3);
//		System.out.println("Employee Record: " + employee2);
		List<Employee> result = employeeDaoImpl.read();
		System.out.println("Employee Records: " + result);
	}

}
