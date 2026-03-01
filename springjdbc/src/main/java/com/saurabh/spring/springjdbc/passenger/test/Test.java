package com.saurabh.spring.springjdbc.passenger.test;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.saurabh.spring.springjdbc.passenger.dao.impl.PassengerDaoImpl;
import com.saurabh.spring.springjdbc.passenger.dto.Passenger;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springjdbc/passenger/test/passengerconfig.xml");
		PassengerDaoImpl passengerDaoImpl = (PassengerDaoImpl) context.getBean("passengerDaoBean");
//		Passenger passenger = new Passenger();
//		passenger.setId(1);
//		passenger.setFirstName("Kenny");
//		passenger.setLastName("Ackerman");
//		passenger.setId(2);
//		passenger.setFirstName("Erwin");
//		passenger.setLastName("Smith");
//		passenger.setId(3);
//		passenger.setFirstName("Hange");
//		passenger.setLastName("Zoe");
//		int result = passengerDaoImpl.create(passenger);
//		System.out.println("Number of records inserted is/are: " + result);
//		passenger.setId(1);
//		passenger.setFirstName("Levi");
//		passenger.setLastName("Ackerman");
//		int result = passengerDaoImpl.update(passenger);
//		System.out.println("Number of records updated is/are: " + result);
//		int result = passengerDaoImpl.delete(3);
//		System.out.println("Number of records deleted is/are: " + result);
		Passenger passenger2 = passengerDaoImpl.read(3);
		System.out.println("Passenger Record: " + passenger2);
		List<Passenger> result = passengerDaoImpl.read();
		System.out.println("Passenger Records: " + result);
	}

}
