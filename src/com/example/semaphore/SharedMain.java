package com.example.semaphore;

import java.util.concurrent.Semaphore;

public class SharedMain {
	public static void main(String[] args) {
		SharedResource s = new SharedResource();

		Thread t1 = new Thread(() -> {
			s.producer();
		});
		Thread t2 = new Thread(() -> {
			s.producer();
		});
		t1.start();
		t2.start();

	}
}
