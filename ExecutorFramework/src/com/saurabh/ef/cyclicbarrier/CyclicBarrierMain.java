package com.saurabh.ef.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierMain {

	public static void main(String[] args) {
		int numberOfServices = 4;
//		args -> number of threads, barrierAction
		CyclicBarrier barrier = new CyclicBarrier(numberOfServices, new Runnable() {

			@Override
			public void run() {
				System.out.println("All systems are up and running. System startup complete.");
			}
		});

		Thread webServerThread = new Thread(new SubSystem("Web Server", 2000, barrier));
		Thread databaseThread = new Thread(new SubSystem("Database", 4000, barrier));
		Thread cacheThread = new Thread(new SubSystem("Cache", 3000, barrier));
		Thread messagingServiceThread = new Thread(new SubSystem("Messaging Service", 3500, barrier));

		webServerThread.start();
		databaseThread.start();
		cacheThread.start();
		messagingServiceThread.start();

	}

}

class SubSystem implements Runnable {

	private String name;
	private int initializationTime;
	private CyclicBarrier barrier;

	public SubSystem(String name, int initializationTime, CyclicBarrier barrier) {
		this.name = name;
		this.initializationTime = initializationTime;
		this.barrier = barrier;
	}

	@Override
	public void run() {
		try {
			System.out.println(name + " initialization started.");
			Thread.sleep(initializationTime);
			System.out.println(name + " initialization complete.");
			barrier.await();
		} catch (InterruptedException | BrokenBarrierException e) {
			Thread.currentThread().interrupt();
		}
	}

}