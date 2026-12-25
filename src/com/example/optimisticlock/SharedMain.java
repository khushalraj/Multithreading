package com.example.optimisticlock;

public class SharedMain {
	public static void main(String[] args) {
		SharedResource r1 = new SharedResource();

		Thread t1 = new Thread(() -> {
			r1.producer();
		});
		Thread t2 = new Thread(() -> {
			r1.consumer();
		});
		;
		t1.start();
		t2.start();
		
	}
}
