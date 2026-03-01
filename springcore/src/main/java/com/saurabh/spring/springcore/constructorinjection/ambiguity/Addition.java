package com.saurabh.spring.springcore.constructorinjection.ambiguity;

public class Addition {

	public Addition(int a, int b) {
		System.out.println("Inside constructor INT");
	}

	public Addition(double a, double b) {
		System.out.println("Inside constructor Double");
		System.out.println(a);
		System.out.println(b);
	}

	public Addition(double a, int b) {
		System.out.println("Inside constructor Mixed");
		System.out.println(a);
		System.out.println(b);
	}

//	public Addition(String a, String b) {
//		System.out.println("Inside constructor String");
//	}

}
