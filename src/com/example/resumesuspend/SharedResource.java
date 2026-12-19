package com.example.resumesuspend;

public class SharedResource {

	private boolean isItemPresent = false;

	public synchronized void produce() {
		System.out.println("Lock acquired");
		isItemPresent = true;
		try {

			Thread.sleep(8000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
