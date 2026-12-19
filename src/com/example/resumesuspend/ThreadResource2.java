package com.example.resumesuspend;

public class ThreadResource2 extends Thread{
	public void run()
	{
		for(int i=1; i<=6; i++)
		{
			try
			{
				System.out.println(" th r1 :  "+i);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
