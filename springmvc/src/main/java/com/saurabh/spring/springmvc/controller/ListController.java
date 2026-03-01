package com.saurabh.spring.springmvc.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.saurabh.spring.springmvc.dto.Employee;

@Controller
public class ListController {

	@RequestMapping("/readList")
	public ModelAndView sendList() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("displayList");
		Employee employee1 = new Employee();
		employee1.setId(17);
		employee1.setName("Android 17");
		employee1.setSalary(10000);
		
		Employee employee2 = new Employee();
		employee2.setId(18);
		employee2.setName("Android 18");
		employee2.setSalary(100000);
		
		Employee employee3 = new Employee();
		employee3.setId(19);
		employee3.setName("Android 19");
		employee3.setSalary(1000000);
		
		
		ArrayList<Employee> employees = new ArrayList<>();
		employees.add(employee1);
		employees.add(employee2);
		employees.add(employee3);
		modelAndView.addObject("employees", employees );
		return modelAndView;
	}
}
