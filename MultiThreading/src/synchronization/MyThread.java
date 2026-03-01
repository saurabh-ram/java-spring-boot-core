package synchronization;

public class MyThread extends Thread {

	Counter counter;
	DisplayMessage dm;
	String name;

	public MyThread(DisplayMessage dm, String name) {
		this.dm = dm;
		this.name = name;
	}

	public MyThread(Counter counter, String name) {
		this.counter = counter;
		this.name = name;
	}

	@Override
	public void run() {
		if (dm != null) {
			dm.sayHello(name);
		}
		if (counter != null) {
			for (int i = 0; i < 1000; i++) {
				counter.increment();
			}
		}
	}
}
