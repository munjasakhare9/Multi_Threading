package com.demo.user_and_daeman;

public class Thread2 extends Thread {
	public void run() {
		for (int j = 11; j <= 100; j++) {
			System.out.println("j = " + j);

			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("Exit from Thread2");
	}
}
