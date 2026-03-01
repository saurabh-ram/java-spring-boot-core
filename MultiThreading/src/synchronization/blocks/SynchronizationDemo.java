package synchronization.blocks;

public class SynchronizationDemo {

	public static void main(String[] args) {
		
		DisplayMessage dm = new DisplayMessage();
		
		MyThread t1 = new MyThread(dm, "Mamoru");
		MyThread t2 = new MyThread(dm, "Gouenji");
		
		t1.start();
		t2.start();
	}

}
