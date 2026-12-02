package com.demo.user_and_daeman;

public class Main {
	public static void main(String[] args) {
		Thread1 t1 = new Thread1();

		Thread2 t2 = new Thread2();
		
		t1.setName("Thread1");
		t2.setName("Thread2");
		t2.setDaemon(true);
		
		t1.start();
		t2.start();
		
		System.out.println("Exit from main");
	}
}
