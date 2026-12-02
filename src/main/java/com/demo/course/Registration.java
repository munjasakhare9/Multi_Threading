package com.demo.course;

public class Registration extends Thread {
	Course course;
	int roolNo;

	public Registration(Course course, int roolNo) {
		super();
		this.course = course;
		this.roolNo = roolNo;
	}

	public void run() {
		course.registrationForCourse(roolNo);
	}
}
