
public class MultiThreaded extends Thread{
	
	public static void main(String[] args) throws InterruptedException {
		
		Thread currentThread = Thread.currentThread();
		System.out.println("Thread name is " + currentThread.getName());
		
		MultiThreaded mt = new MultiThreaded();
		mt.start();
		
		for (int j = 1; j <= 200; j++) {
			System.out.print("j: " + j + "\t");
			Thread.sleep(1000);
		}
	}
	
	public void run() {
		
		Thread currentThread = Thread.currentThread();
		currentThread.setName("Print 200 Numbers");
		System.out.println("Thread name is...    " + currentThread.getName());
		
		for (int i = 1; i <= 200; i++) {
			System.out.print("i: " + i + "\t");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("Child Thread Exiting");
			}
		}
	}
	
}
