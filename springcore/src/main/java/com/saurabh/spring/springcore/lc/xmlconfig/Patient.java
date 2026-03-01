package com.saurabh.spring.springcore.lc.xmlconfig;

public class Patient {

	private int id;

	public int getId() {
		System.out.println("Inside the setter method");
		return id;
	}

	public void setId(int id) {
		System.out.println("Inside SetId Method");
		this.id = id;
	}

	public void hi() {
		System.out.println("Inside Hi Method");
	}

	public void bye() {
		System.out.println("Inside Bye Method");
	}

	@Override
	public String toString() {
		return "Patient [id=" + id + "]";
	}

}
