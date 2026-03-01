package synchronization.classlock;

public class SynchronizationDemo {

	public static void main(String[] args) {
		
		MyThread t1 = new MyThread("Mamoru");
		MyThread t2 = new MyThread("Gouenji");
		
		t1.start();
		t2.start();
	}

}
