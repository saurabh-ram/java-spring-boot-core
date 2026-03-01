package synchronization.blocks;

public class DisplayMessage {

	public void sayHello(String name) {
		System.out.println("What's your name?");
		System.out.println(name);
		try {
			synchronized (this) {
//			synchronized (DisplayMessage.class) {
//			synchronized (name) {
				for (int i = 1; i <= 10; i++) {
					System.out.println("What's Up " + name);
					Thread.sleep(2000);
				}
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
