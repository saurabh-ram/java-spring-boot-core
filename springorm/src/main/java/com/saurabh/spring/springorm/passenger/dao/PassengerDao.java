package com.saurabh.spring.springorm.passenger.dao;

import java.util.List;

import com.saurabh.spring.springorm.passenger.entity.Passenger;

public interface PassengerDao {

	int create(Passenger employee);

	void update(Passenger employee);

	void delete(Passenger employee);

	Passenger find(int id);

	List<Passenger> findAll();

}
