package com.example.resumesuspend;

public class ThreadResource1 extends Thread{

	public void run()
	{
		for(int i=1; i<=6; i++)
		{
			try
			{
				System.out.println(" th r2 : "+i);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
