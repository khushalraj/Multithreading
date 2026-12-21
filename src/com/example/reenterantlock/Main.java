package com.example.reenterantlock;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
public static void main(String[] args) {
	ReentrantLock lock = new ReentrantLock();
	SharedResource resourceOBJ1 = new SharedResource();
	Thread t1 = new Thread(()->{
		resourceOBJ1.producer(lock);
	});
	SharedResource resourceOBJ2 = new SharedResource();
	Thread t2 = new Thread(()->{
		resourceOBJ2.producer(lock);
	});
	t1.start();
	t2.start();
}
}
