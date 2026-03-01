package com.saurabh.ef;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {
		long startTime = System.currentTimeMillis();
		ExecutorService executor = Executors.newFixedThreadPool(3);
//		Thread[] threads = new Thread[9];
		for (int i = 1; i < 10; i++) {
			int finalI = i;
			executor.submit(() -> System.out.println(factorial(finalI)));
//			threads[i - 1] = new Thread(() -> System.out.println(factorial(finalI)));
//			threads[i - 1].start();
		}
//		executor.shutdownNow();
		executor.shutdown();
		try {
			while (!executor.awaitTermination(1, TimeUnit.SECONDS)) {
				System.out.println("Waiting...");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
//		for (Thread thread : threads) {
//			try {
//				thread.join();
//			} catch (InterruptedException e) {
//				Thread.currentThread().interrupt();
//			}
//		}
		System.out.println("Total time: " + (System.currentTimeMillis() - startTime));
	}

	public static long factorial(int n) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			throw new RuntimeException(e.getMessage());
		}
		long result = 1;
		for (int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}
}
