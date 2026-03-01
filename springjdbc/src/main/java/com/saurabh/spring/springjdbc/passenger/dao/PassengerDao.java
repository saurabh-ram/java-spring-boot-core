package com.saurabh.spring.springjdbc.passenger.dao;

import java.util.List;

import com.saurabh.spring.springjdbc.passenger.dto.Passenger;

public interface PassengerDao {

	int create(Passenger employee);

	int update(Passenger employee);

	int delete(int id);

	Passenger read(int id);

	List<Passenger> read();

}
