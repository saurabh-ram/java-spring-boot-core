package lock.reentrantlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {

	public final Lock lock = new ReentrantLock();

	public void outerMethod() {
		lock.lock();
		try {
			System.out.println("Inside Outer method");
			innerMethod();
		} finally {
			lock.unlock();
		}
	}

	public void innerMethod() {
		lock.lock();
		try {
			System.out.println("Inside Inner method");
		} finally {
			lock.unlock();
		}
	}

	public static void main(String[] args) {
		ReentrantExample example = new ReentrantExample();
		example.outerMethod();
	}
}
