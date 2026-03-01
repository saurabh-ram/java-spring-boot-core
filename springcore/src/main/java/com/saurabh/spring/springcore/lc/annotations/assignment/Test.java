package com.saurabh.spring.springcore.lc.annotations.assignment;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class Test {

	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/saurabh/spring/springcore/lc/annotations/assignment/lcannotationsassignmentconfig.xml");
		TicketReservation ticketReservation = (TicketReservation) context.getBean("ticketReservationBean");
		System.out.println("TicketReservation: " + ticketReservation);
//		registerShutdownHook() tells the spring container that it needs to invoke the destroy method
		context.registerShutdownHook();
		context.close();
	}

}
