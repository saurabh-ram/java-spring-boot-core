package com.saurabh.spring.springaop;

public class ProductServiceImpl implements ProductService {

	@Override
	public int multiply(int num1, int num2) {
		System.out.println("Inside multiply method line 1");
		System.out.println("Inside multiply method line 2");
		return num1 * num2;
	}

}
