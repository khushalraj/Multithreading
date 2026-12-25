package com.example.custom;

public class SharedMain {
	public static void main(String[] args) {
		SharedResource shObj = new SharedResource();
		Thread t1 = new Thread(() -> {
			for (int i = 0; i <= 2; i++) {
				shObj.consumer();
			}
		});
		Thread t2 = new Thread(() -> {
			for (int i = 0; i <= 2; i++) {
				shObj.producer();
			}
		});
		t1.start();
		t2.start();
	}
}
