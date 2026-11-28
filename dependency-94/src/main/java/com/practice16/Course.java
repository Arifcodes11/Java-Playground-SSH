package com.practice16;

public class Course {
	String courseName;
	String duration;
	double fees;

	public Course(String courseName, String duration, double fees) {
		this.courseName = courseName;
		this.duration = duration;
		this.fees = fees;
	}

	public String displayCourse() {
		return "Course Name : " + courseName + "\nDuration : " + duration + "\nFees : " + fees;
	}
}
