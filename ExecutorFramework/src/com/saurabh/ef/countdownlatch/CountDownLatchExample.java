package com.saurabh.ef.countdownlatch;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CountDownLatchExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		int numberOfServices = 3;
		ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
		CountDownLatch latch = new CountDownLatch(numberOfServices);

//		Future<String> future1 = executorService.submit(new DependentService(latch));
//		Future<String> future2 = executorService.submit(new DependentService(latch));
//		Future<String> future3 = executorService.submit(new DependentService(latch));
		for (int i = 0; i < numberOfServices; i++) {
			executorService.submit(new DependentService(latch));
		}

//		latch.await();
		latch.await(5, TimeUnit.SECONDS);
//		future1.get();
//		future2.get();
//		future3.get();

//		executorService.invokeAll(Arrays.asList(new DependentService[]{new DependentService(), new DependentService(), new DependentService()}));
		System.out.println("All dependent services are up and running.");
		executorService.shutdown();
	}
}

class DependentService implements Callable<String> {

	private final CountDownLatch latch;

	public DependentService(CountDownLatch latch) {
		this.latch = latch;
	}

	@Override
	public String call() throws Exception {
		try {
			Thread.sleep(6000);
			System.out.println(Thread.currentThread().getName() + " service started.");
		} finally {
			latch.countDown();
		}
		return "OK";
	}

	public CountDownLatch getLatch() {
		return latch;
	}

}
