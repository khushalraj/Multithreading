package com.example.readwritelock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ResourceMain {
	public static void main(String[] args) {
		SharedReosurce sh1 = new SharedReosurce();
		SharedReosurce sh2 = new SharedReosurce();
		ReadWriteLock lock = new ReentrantReadWriteLock();

		Thread t1 = new Thread(() -> {
			sh1.producer(lock);
		});

		Thread t2 = new Thread(() -> {
			sh1.producer(lock);
		});

		Thread t3 = new Thread(() -> {
			sh2.consumer(lock);
		});

		t1.start();
		t2.start();
		t3.start();

	}

}
