package com.demo.main;

class MyThread1 extends Thread {

	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("i = " + i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class MyThread2 implements Runnable {

	@Override
	public void run() {
		for (int j = 11; j <= 20; j++) {
			System.out.println("j = " + j);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

public class Program1 {
	public static void main(String[] args) {
		MyThread1 myThread1 = new MyThread1();

		MyThread2 myThread2 = new MyThread2();
		
		Thread thread = new Thread(myThread2);
		
		myThread1.setPriority(3);
		thread.setPriority(10);
		
		myThread1.start();
		thread.start();
	}
}
