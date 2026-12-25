package com.example.optimisticlock;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {

	int a = 10;
	StampedLock lock = new StampedLock();

	public void producer() {			
		long stamp = lock.tryOptimisticRead();

		try {
			System.out.println(" read optimistic lock taken ");
			a = 11;
			Thread.sleep(4000);
			if (lock.validate(stamp)) {
				System.out.println(" value is  updated successfully ");
			} else {
				System.out.println(" rollback of your work ");
				a = 11;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void consumer() {
		long stamp = lock.writeLock();
		System.out.println("lock is acquired by : " + Thread.currentThread().getName());
		try {
			System.out.println(" performing some work ");
			a = 9;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			lock.unlockWrite(stamp);
			System.out.println("lock is released by : " + Thread.currentThread().getName());
		}
	}
}
