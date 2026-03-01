package yield;

public class YieldDemo {

	public static void main(String[] args) {
		MyThread t = new MyThread();
		t.start();
		
		for (int i = 1; i <= 3; i++) {
			System.out.println("Main Thread");
		}
	}

}
