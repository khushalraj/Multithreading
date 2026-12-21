package com.example.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

	private Queue<Integer> sharedBuffer;
	private int bufferedSize;

	public SharedResource(int bufferedSize) {
		this.bufferedSize = bufferedSize;
		this.sharedBuffer = new LinkedList<Integer>();
	}

	public synchronized void additem(int item) { // If Buffer is full waiting for consumer to consume the item
		if (sharedBuffer.size() == bufferedSize) {
			try {
				System.out.println("Buffer is full, producer is waiting for consumer");
				wait();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		sharedBuffer.add(item);
		System.out.println(" produced item :" + item);
		// notify the consumer that there are items to consume now
		notify();

	}
   
	public synchronized int getItem() {
		while (sharedBuffer.isEmpty()) {
			try {
				wait();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		int item = sharedBuffer.poll();
		System.out.println(" item consumed : " + item);
		notify();
		return item;

	}
	
}
