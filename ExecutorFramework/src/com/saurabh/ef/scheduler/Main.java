package com.saurabh.ef.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
		long startTime = System.currentTimeMillis();
//		scheduler.schedule(() -> System.out.println("Task executed for 5 seconds!"), 5, TimeUnit.SECONDS);
		scheduler.scheduleAtFixedRate(
				() -> System.out.println("Task executed every 5 seconds!" + (System.currentTimeMillis() - startTime)),
				5, 3, TimeUnit.SECONDS);
		scheduler.scheduleWithFixedDelay(
				() -> System.out.println("Task executed every 5 seconds delay!" + (System.currentTimeMillis() - startTime)),
				5, 3, TimeUnit.SECONDS);
		scheduler.schedule(() -> {
			System.out.println("Initiating shutdown...");
			scheduler.shutdown();
		}, 20, TimeUnit.SECONDS);
	}

}
