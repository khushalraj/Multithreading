package com.example.thread;

public class ThreadMain {
public static void main(String[] args) {
   System.out.println("Going inside main thread : "+Thread.currentThread().getName());
	MultithreadLearning runnableObj = new MultithreadLearning();
	Thread t= new Thread(runnableObj);
    t.start();
    System.out.println("Finish main method : "+Thread.currentThread().getName());
}
}
