package com.practice11;

public class Student {
	String studentName;
	int studentId;

	Course course;

	public Student(String studentName, int studentId) {
		this.studentName = studentName;
		this.studentId = studentId;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public void display() {
		System.out.println("Student Name : " + studentName);
		System.out.println("Student ID : " + studentId);
		System.out.println(course.displayCourse());
	}
}
