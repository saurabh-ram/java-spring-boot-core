package com.example.demo.employee;

public class Employee implements Comparable<Employee>{

	private String name;
	private int age;
	private int exp;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	public Employee(String name, int age, int exp) {
		super();
		this.name = name;
		this.age = age;
		this.exp = exp;
	}

	public Employee() {
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", exp=" + exp + "]";
	}

	@Override
	public int compareTo(Employee employee) {
		int exp1 = this.exp;
		int exp2 = employee.getExp();
		if (exp1 < exp2) {
			return -1;
		} else if (exp1 > exp2) {
			return 1;
		} else {
			return 0;
		}
	}

}
