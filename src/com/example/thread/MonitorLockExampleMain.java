package com.example.thread;

public class MonitorLockExampleMain {
public static void main(String[] args) {
	MonitorLockExample m = new MonitorLockExample();
	Thread t1 = new Thread(()->{m.task1();});
	Thread t2 = new Thread(()->{m.task2();});
	Thread t3 = new Thread(()->{m.task3();});
	t1.start();
	t2.start();
	t3.start();
}
}
