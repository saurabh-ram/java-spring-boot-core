package daemon;

public class DaemonDemo {
	
	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().isDaemon());
		
		MyThraed myThraed = new MyThraed();
		myThraed.setDaemon(true);
		System.out.println(myThraed.isDaemon());
		myThraed.start();
	}
}
