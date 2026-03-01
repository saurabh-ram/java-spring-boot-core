package com.saurabh.ef.cyclicbarrier;

import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		int numberOfServices = 3;
		ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
		CyclicBarrier barrier = new CyclicBarrier(numberOfServices);

		executorService.submit(new DependentService(barrier));
		executorService.submit(new DependentService(barrier));
		executorService.submit(new DependentService(barrier));

		barrier.reset();

		System.out.println("All dependent services are up and running.");
		executorService.shutdown();
	}

}

class DependentService implements Callable<String> {

	private final CyclicBarrier barrier;

	public DependentService(CyclicBarrier latch) {
		this.barrier = latch;
	}

	@Override
	public String call() throws Exception {
		System.out.println(Thread.currentThread().getName() + " service started.");
		Thread.sleep(1000);
		System.out.println(Thread.currentThread().getName() + " is waiting at the barrier.");
		barrier.await();
		return "OK";
	}

	public CyclicBarrier getLatch() {
		return barrier;
	}

}
