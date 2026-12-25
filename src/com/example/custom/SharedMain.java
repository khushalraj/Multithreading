package com.example.custom;

public class SharedMain {
	public static void main(String[] args) {
		SharedResource shObj = new SharedResource();
		Thread t1 = new Thread(() -> {
			shObj.consumer();
		});
		Thread t2 = new Thread(() -> {
			shObj.producer();
		});
		t1.start();
		t2.start();
	}
}
