package com.example.stampedlock;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {

	boolean itemPresent = false;
	StampedLock lock = new StampedLock();

	public void producer() {
		long stamp = lock.readLock();
		System.out.println(stamp);
		try {
			System.out.println(" lock acquired by : " + Thread.currentThread().getName());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			lock.unlockRead(stamp);
			System.out.println(" lock is released by : " + Thread.currentThread().getName());
		}

	}
	public void consumer() {
		long stamp = lock.writeLock();
		System.out.println(stamp);
		try
		{
			
			System.out.println(" lock is aquired by : "+Thread.currentThread().getName());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			lock.unlockWrite(stamp);
		}
	}
}
