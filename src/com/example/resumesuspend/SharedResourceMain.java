package com.example.resumesuspend;

public class SharedResourceMain {
	public static void main(String[] args) {
		SharedResource sharedObj = new SharedResource();
		System.out.println(" main thread started ");
		Thread t1 = new Thread(() -> {
			System.out.println("thread1 calling produce method");

			sharedObj.produce();
		});
		t1.start();

		Thread t2 = new Thread(() -> {
			System.out.println("thread2 calling produce method");

			sharedObj.produce();
		});
		t2.start();

		try {
			System.out.println(" main thread is waiting for t1 to finish now ");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(" main thrwad finishes its work ");
	}
}
//		Thread t2 = new Thread(() -> {
//              
//			System.out.println("thread2 is starting");
//			sharedObj.produce();
//		});

//		t2.start();
