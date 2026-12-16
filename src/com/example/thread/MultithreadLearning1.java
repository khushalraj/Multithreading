package com.example.thread;

public class MultithreadLearning1 extends Thread{
@Override
public void run() {
	// TODO Auto-generated method stub
	System.out.println("code executed by thread : " + Thread.currentThread().getName());
}
}
