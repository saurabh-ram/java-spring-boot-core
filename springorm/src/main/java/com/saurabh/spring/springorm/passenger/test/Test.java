package com.saurabh.spring.springorm.passenger.test;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.saurabh.spring.springorm.passenger.dao.PassengerDao;
import com.saurabh.spring.springorm.passenger.entity.Passenger;

public class Test {

	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springorm/passenger/test/passengerconfig.xml");
		PassengerDao passengerDaoImpl = (PassengerDao) context.getBean("passengerDaoBean");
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
//		passengerDaoImpl.update(passenger);
//		passengerDaoImpl.delete(passenger);
		Passenger passenger2 = passengerDaoImpl.find(3);
		System.out.println("Passenger Record: " + passenger2);
		List<Passenger> result = passengerDaoImpl.findAll();
		System.out.println("Passenger Records: " + result);
	}

}
