package com.saurabh.ef;

public class CheckProcessorTask implements Runnable {

	String name;
	
	
	public CheckProcessorTask(String name) {
		super();
		this.name = name;
	}


	@Override
	public void run() {
		System.out.println(name + " Check Processor has began processing the check" + Thread.currentThread().getName());
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(name + " Check Processor has completed processing the check" + Thread.currentThread().getName());
	}

}
