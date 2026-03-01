package synchronization;

public class SynchronizationDemo {

	public static void main(String[] args) throws InterruptedException {
		
		DisplayMessage dm = new DisplayMessage();
		
		MyThread t1 = new MyThread(dm, "Mamoru");
		MyThread t2 = new MyThread(dm, "Gouenji");
		
		Counter counter = new Counter();
		MyThread t3 = new MyThread(counter, "Endou Mamoru");
		MyThread t4 = new MyThread(counter, "Shuuya Gouenji");
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t1.join();
		t2.join();
		t3.join();
		t4.join();
		System.out.println("Count is: " + counter.getCount());
	}

}
