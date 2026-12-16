package com.example.thread;

public class ThreadMain1 {
public static void main(String[] args) {
	MultithreadLearning1 t1 = new MultithreadLearning1();
	System.out.println("going inside main method : "+Thread.currentThread().getName());
	t1.start();
	System.out.println("finish main method : "+Thread.currentThread().getName());
	
}
}
