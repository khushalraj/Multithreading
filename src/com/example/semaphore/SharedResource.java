package com.example.semaphore;

import java.util.concurrent.Semaphore;

public class SharedResource {
	boolean itemPresent = false;
	Semaphore lock = new Semaphore(2);

	public void producer() {

		try {
			lock.acquire();
			System.out.println(" lock is acquired by : " + Thread.currentThread().getName());
			itemPresent = true;
			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println(" lock is released by : " + Thread.currentThread().getName());
			lock.release();
		}
	}
}
