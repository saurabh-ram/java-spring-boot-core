package interrupt;

public class MyThread extends Thread {

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 3; i++) {
				Thread.sleep(2000);
				System.out.println("I am a lazy Thread");
				Thread.yield();
			}
		} catch (InterruptedException e) {
			System.out.println("Got Interrupted");
		}
	}
}
