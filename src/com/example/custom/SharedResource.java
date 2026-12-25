package com.example.custom;

import java.util.concurrent.locks.Condition;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {
	boolean itemPresent = false;
	ReentrantLock lock = new ReentrantLock();
	Condition condition = lock.newCondition();

	public void producer() {
		try {
			lock.lock();
			System.out.println(" producer lock is aquired by : " + Thread.currentThread().getName());
			while (!itemPresent) {
				// producer is wait for consumer to consume the items
				condition.await();
			}
			itemPresent = true;
			System.out.println(" item produced ");
			condition.signal();
		}

		catch (Exception e) {
			e.printStackTrace();
		}

		finally {
			lock.unlock();
			System.out.println(" lock is released by : " + Thread.currentThread().getName());
		}
	}

	public void consumer() {
		try {
			lock.lock();
			System.out.println(" consumer lock aquired by : " + Thread.currentThread().getName());
			while (itemPresent) {
				condition.await();
			}
			itemPresent = false;
			System.out.println(" item consumed ");
			condition.signal();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			lock.unlock();
			System.out.println(" consumer lock released by : " + Thread.currentThread().getName());
		}
	}

}
