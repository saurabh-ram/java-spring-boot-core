package lock.countdownlatch;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CountDownLatchExample {

	public final Lock lock = new ReentrantLock();
//	To make it deterministic, use a stronger synchronization mechanism "latch".
	public CountDownLatch latch = new CountDownLatch(1);

	Thread threadA = new Thread(() -> {
		lock.lock();
		try {
			System.out.println("Thread A acquired the lock");
			latch.countDown(); // Let thread B try now
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			lock.unlock();
			System.out.println("Thread A released the lock");
		}
	});

	Thread threadB = new Thread(() -> {
		try {
			latch.await(); // Wait for A to get the lock
			System.out.println("Thread B trying to acquire the lock...");
			lock.lockInterruptibly();
			try {
				System.out.println("Thread B acquired the lock");
			} finally {
				lock.unlock();
			}
		} catch (InterruptedException e) {
			System.out.println("Thread B interrupted while waiting");
		}
	});

	public static void main(String[] args) {
		CountDownLatchExample latchExample = new CountDownLatchExample();
		latchExample.threadB.start();
		latchExample.threadA.start();
	}
}
