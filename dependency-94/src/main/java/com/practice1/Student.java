package com.practice1;

public class Student {
	String studentName;
	int studentId;

	Course course;

	public Student(String studentName, int studentId, Course course) {
		this.studentName = studentName;
		this.studentId = studentId;
		this.course = course;
	}

	public void displayStudent() {
		System.out.println("Student Name : " + studentName);
		System.out.println("Student ID : " + studentId);

		System.out.println(course.displayCourse());
	}
}
