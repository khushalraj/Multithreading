package com.example.thread;

public class MonitorLockExampleMain {
public static void main(String[] args) {
	MonitorLockExample m = new MonitorLockExample();
	MonitorThreadRunnable runnableObj = new MonitorThreadRunnable(m);
	Thread t1 = new Thread(runnableObj);
	Thread t2 = new Thread(()->{m.task2();});
	Thread t3 = new Thread(()->{m.task3();});
	t1.start();
	t2.start();
	t3.start();
}
}
