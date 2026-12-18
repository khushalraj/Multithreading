package com.example.thread;

public class SharedResourceMain {
public static void main(String[] args) {
	SharedResource sharedObj = new SharedResource();
	
	Thread producerThread = new Thread(()->{
		sharedObj.addItem();
	});
	
	Thread consumerThread = new Thread(()->{
		sharedObj.consumeItem();
	});
	
	producerThread.start();
	consumerThread.start();
	
}
}
