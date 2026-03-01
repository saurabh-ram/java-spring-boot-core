package synchronization;

public class DisplayMessage {

	public synchronized void sayHello(String name) {
		System.out.println("What's your name?");
		System.out.println(name);
		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println("What's Up " + name);
				Thread.sleep(200);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
