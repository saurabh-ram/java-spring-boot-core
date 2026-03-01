package threadgroups;

public class ThreadGroupMethods {

	public static void main(String[] args) throws InterruptedException {
		ThreadGroup mtg = new ThreadGroup("MyThreadGroup");
		
		CustomThread thread1 = new CustomThread(mtg, "Thread 1");
		CustomThread thread2 = new CustomThread(mtg, "Thread 2");
		CustomThread thread3 = new CustomThread(mtg, "Thread 3");
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		System.out.println(mtg.activeCount());
		
		mtg.list();
		
//		If sleep time is same for custom thread and main thread then mtg.list() will give different result for each run.
		CustomThread.sleep(5000);
		System.out.println(mtg.activeCount());
		mtg.list();
	}

}
