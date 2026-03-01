package com.example.demo;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.example.demo.employee.Employee;
import com.example.demo.employee.EmployeeService;

public class TestEmployee extends DemoApplicationTests {

	@Override
	@Before
	public void setUp() {
		super.setUp();
	}

	@Test
	public void testEmpList() throws Exception {
		String uri = "/";
		MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri).accept(MediaType.APPLICATION_JSON_VALUE))
				.andReturn();
		int status = mvcResult.getResponse().getStatus();
		assertEquals(200, status);

		String content = mvcResult.getResponse().getContentAsString();
		Employee[] empList = super.mapFromJson(content, Employee[].class);
		assertTrue(empList.length > 0);
	}

	@Test
	public void testEmpListWithNoPage() throws Exception {
		String uri = "/employee";
		MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri).accept(MediaType.APPLICATION_JSON_VALUE))
				.andReturn();
		int status = mvcResult.getResponse().getStatus();
		assertEquals(404, status);
	}

	@Test
	public void testEmpListWithSorting() throws Exception {
		String uri = "/";
		MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri).accept(MediaType.APPLICATION_JSON_VALUE))
				.andReturn();
		int status = mvcResult.getResponse().getStatus();
		assertEquals(200, status);

		String content = mvcResult.getResponse().getContentAsString();
		Employee[] empList = super.mapFromJson(content, Employee[].class);
		assertTrue(empList[0].getName().equals("Sandhya"));
		assertTrue(empList[4].getName().equals("Tim"));
		assertEquals(5, empList.length);

	}

	@Test
	public void testEmpListWithSort() throws Exception {
		EmployeeService empSrvc = mock(EmployeeService.class);

		Employee e1 = new Employee("Kemp", 24, 2);
		Employee e2 = new Employee("Sandhya", 20, 0);
		Employee e3 = new Employee("Anil", 22, 3);
		Employee e4 = new Employee("Kumar", 30, 6);
		Employee e5 = new Employee("Tim", 32, 7);

		List<Employee> eList = Arrays.asList(e1, e2, e3, e4, e5);

		when(empSrvc.getEmployees()).thenReturn(eList);

		Collections.sort(empSrvc.getEmployees());
		List<Employee> result = empSrvc.getEmployees();

		assertEquals("Sandhya", result.get(0).getName());
		assertEquals("Tim", result.get(4).getName());

	}
}
