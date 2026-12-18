package com.example.thread;

public class MonitorLockExample {

	public synchronized void task1() {
		System.out.println("before task1 synchronized");
		try {
			System.out.println(" inside task1 ");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public synchronized void task2() {
		System.out.println(" task2  before syncrhonized ");

		synchronized (this) {

			System.out.println(" inside task2 ");
		}

	}

	public void task3() {
		System.out.println(" inside task3 ");
	}
}
