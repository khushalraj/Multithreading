package com.example.thread1;

import java.util.ArrayList;
import java.util.List;

public class SharedResourceMain {
	public static void main(String[] args) {
		SharedResource sharedObj = new SharedResource(4);
        

		Thread producerThread = new Thread(() -> {
			for(int i=1; i<=6; i++)
			{
				sharedObj.addItem(i);
				
			}
		
		});

		Thread consumeThread = new Thread(() -> {
			for(int i=1; i<=6; i++)
			{
				sharedObj.getItem();
				
			}

		});
		producerThread.start();
		consumeThread.start();

	}
}
