package threadgroups;

public class ThreadGroupDemo {

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().getThreadGroup().getName());
		System.out.println(Thread.currentThread().getThreadGroup().getParent().getName());
		
		ThreadGroup parent = new ThreadGroup("Parent");
		System.out.println(parent.getName());
		ThreadGroup child = new ThreadGroup(parent, "Child");
		System.out.println(child.getName());
		System.out.println(child.getParent().getName());
		
		Thread thread1 = new Thread(child, "Thread 1");
		Thread thread2 = new Thread(child, "Thread 2");
		System.out.println(thread1.getThreadGroup().getName());
		System.out.println("Priority for Thread 1 -> " + thread1.getPriority());
		System.out.println("Priority for Thread 2 -> " + thread2.getPriority());
		thread1.setPriority(4);
		child.setMaxPriority(4);
		System.out.println("Priority got set via setPriority() for Thread 1 -> " + thread1.getPriority());
		System.out.println("Priority is not changed, even after setPriority() and setMaxPriority() for Thread 2 -> " + thread2.getPriority());
		Thread thread3 = new Thread(child, "Thread 3");
		System.out.println("Priority got set via setMaxPriority() for Thread 3 -> " + thread3.getPriority());
	}

}
