package com.demo.course;

public class Course {
	private String courseName;
	private int numberOfSeatAvailable;

	public Course(String courseName, int numberOfSeatAvailable) {
		super();
		this.courseName = courseName;
		this.numberOfSeatAvailable = numberOfSeatAvailable;
	}

	public synchronized void registrationForCourse(int rollNo) {
		try {
			if (this.numberOfSeatAvailable - 1 < 0) {
				throw new Exception("Sorry, seats are not available!. Your rollNo : " + rollNo);
			}

			Thread.sleep(1000);
			numberOfSeatAvailable -= 1;

			System.out.println("Booking successful!!! your rollNo is : " + rollNo);

			System.out.println("Available seats now : " + this.numberOfSeatAvailable);
		} catch (Exception e) {
			System.out.println("ERROR : " + e.getMessage());
		}
	}

}
