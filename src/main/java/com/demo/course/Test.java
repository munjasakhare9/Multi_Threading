package com.demo.course;

public class Test {
	public static void main(String[] args) {
		Course course = new Course("CSE", 1);

		Registration t1 = new Registration(course, 101);

		Registration t2 = new Registration(course, 102);
		
		t1.start();
		t2.start();
	}
}
