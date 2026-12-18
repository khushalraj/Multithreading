package com.example.producerconsumer;

import java.util.ArrayList;
import java.util.List;

public class SharedResourceMain {
	public static void main(String[] args) {
		SharedResource sharedObj = new SharedResource(3);
		Thread producerThread = new Thread(() -> {
			for (int i = 1; i <= 6; i++) {
				sharedObj.additem(i);
			}
		});
		Thread consumerThread = new Thread(() -> {
			for (int i = 1; i <= 6; i++) {
				sharedObj.getItem();
			}
		});
        producerThread.start();
        consumerThread.start();
	}
}
