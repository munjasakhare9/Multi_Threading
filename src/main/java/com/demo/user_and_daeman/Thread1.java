package com.demo.user_and_daeman;

public class Thread1 extends Thread {

	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("i = " + i);
			
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("Exit from Thread1");
	}
}
