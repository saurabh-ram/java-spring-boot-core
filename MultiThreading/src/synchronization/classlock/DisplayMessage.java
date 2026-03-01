package synchronization.classlock;

public class DisplayMessage {

	public static synchronized void sayHello(String name) {
		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println("What's Up " + name);
				Thread.sleep(2000);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
