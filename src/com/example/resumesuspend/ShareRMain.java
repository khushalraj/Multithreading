package com.example.resumesuspend;



public class ShareRMain {
public static void main(String[] args) {
	ThreadResource1 t1 = new ThreadResource1();
	t1.start();
	ThreadResource2 t2 = new ThreadResource2();
	t2.start();
    try
    {
    	t1.join();
    }
    catch (Exception e) {
		e.printStackTrace();
	}
	
}
}
