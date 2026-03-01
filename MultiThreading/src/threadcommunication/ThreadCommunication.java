package threadcommunication;

class SharedResource {

	private int data;
	private boolean hasData;

	public synchronized void produce(int value) {
		if (hasData) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		hasData = true;
		this.data = value;
		System.out.println("Produced: " + value);
		notify();
	}

	public synchronized int consume() {
		if (!hasData) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		hasData = false;
		int value = this.data;
		notify();
		System.out.println("Consumed: " + value);
		return value;
	}

}

class Producer implements Runnable {

	SharedResource resource;

	public Producer(SharedResource resource) {
		this.resource = resource;
	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			resource.produce(i);
			System.out.println("Produced value: " + i);
		}
	}

}

class Consumer implements Runnable {

	SharedResource resource;

	public Consumer(SharedResource resource) {
		this.resource = resource;
	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			int value = resource.consume();
			System.out.println("Consumed value: " + value);
		}
	}

}

public class ThreadCommunication {

	public static void main(String[] args) {
		SharedResource resource = new SharedResource();
		Thread producerThread = new Thread(new Producer(resource));
		Thread consumerThread = new Thread(new Consumer(resource));
		producerThread.start();
		consumerThread.start();
	}
}