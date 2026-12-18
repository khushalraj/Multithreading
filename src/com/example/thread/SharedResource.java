package com.example.thread;

public class SharedResource {
	boolean isItemPresent = false;

	public synchronized void addItem() {
		System.out.println(" producer thread inside produceItem  method"+Thread.currentThread().getName());
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		isItemPresent = true;
		notifyAll();
	}

	public synchronized void consumeItem() {

		System.out.println("consumer thread inside consumeItem method"+Thread.currentThread().getName());
		while (!isItemPresent) {
			try {
				wait();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		System.out.println("Consumer thread consumed the items");
		isItemPresent = false;
	}
}
