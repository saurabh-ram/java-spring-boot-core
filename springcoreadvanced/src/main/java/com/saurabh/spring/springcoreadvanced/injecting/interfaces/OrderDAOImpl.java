package com.saurabh.spring.springcoreadvanced.injecting.interfaces;

import org.springframework.stereotype.Component;

@Component("daoBean")
public class OrderDAOImpl implements OrderDAO {

	@Override
	public void createOrder() {
		System.out.println("Inside Order DAO createOrder()");
	}

}
