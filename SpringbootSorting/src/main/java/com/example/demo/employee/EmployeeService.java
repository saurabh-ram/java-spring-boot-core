package com.example.demo.employee;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	public List<Employee> getEmployees() {
		List<Employee> empList = Arrays.asList(new Employee("Kemp", 24, 2), new Employee("Sandhya", 20, 0), new Employee("Anil", 22, 3), new Employee("Kumar", 30, 6),  new Employee("Tim", 32, 7));
		return empList;
	}

}
