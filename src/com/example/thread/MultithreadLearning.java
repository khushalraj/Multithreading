package com.example.thread;

public class MultithreadLearning implements Runnable {

	@Override
	public void run() {
		System.out.println("code executed by thread : " + Thread.currentThread().getName());

	}
}
