package com.example.resumesuspend;

public class JoinExample {
	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			for (int i = 1; i <= 6; i++) {
				try {
					System.out.println(" Thread 1 : " + i);
					System.out.println(Thread.NORM_PRIORITY);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		Thread t2 = new Thread(() -> {
			for (int i = 1; i <= 6; i++) {
				try {
					System.out.println("  Thread 2 :  " + i);
					System.out.println(Thread.MIN_PRIORITY);
					//t1.join();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		t1.start();
		
		t2.start();
		
	}
}
