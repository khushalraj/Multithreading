package com.example.thread1;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

	private Queue<Integer> sharedBuffer;
	private int bufferSize;
	
	
	public SharedResource(int bufferSize)
	{
		this.bufferSize = bufferSize;
		this.sharedBuffer = new LinkedList<Integer>();
	}

	public synchronized void addItem(int item) {
		while (sharedBuffer.size() == bufferSize) {
			System.out.println("Buffer is full, producer is waiting for consumer");
			try {
				wait();
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		notify();
	}

	public synchronized int getItem() {
		while (sharedBuffer.isEmpty()) {
			try {
				wait();
				
			} catch (Exception e) {
				e.printStackTrace();
				// TODO: handle exception
			}

		}
		int item = sharedBuffer.poll();
		System.out.println(" item consumed " + item);
		notifyAll();
		return item;
	}
}
