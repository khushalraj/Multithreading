package com.example.readwritelock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedReosurce {

	boolean itemPresent = false;

	public void producer(ReadWriteLock lock) {
		try {
			lock.readLock().lock();
			System.out.println("Read  lock is acquired by : " + Thread.currentThread().getName());
		    Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			lock.readLock().unlock();
			System.out.println("Read lock is released by : " + Thread.currentThread().getName());
		}
	}
	
	public void consumer(ReadWriteLock lock)
	{
		try
		{
			lock.writeLock().lock();
			System.out.println("Write lock is acquired by : "+Thread.currentThread().getName());
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			lock.writeLock().unlock();
			System.out.println("Write lock is released by : "+Thread.currentThread().getName());
		}
	}
}
