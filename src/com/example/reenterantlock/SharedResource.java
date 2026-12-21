package com.example.reenterantlock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

	boolean isItemPresent = false;

	public void producer(ReentrantLock lock) {
		try {
			lock.lock();
			System.out.println(" lock is acquired by : " + Thread.currentThread().getName());
			isItemPresent = true;
			Thread.sleep(4000);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			lock.unlock();
			System.out.println("lock is releassed by : " + Thread.currentThread().getName());
		}

	}

}
