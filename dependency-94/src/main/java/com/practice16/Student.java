package com.practice16;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	String studentName;
	int studentId;

	@Autowired
	Course course;

	public Student(String studentName, int studentId) {
		this.studentName = studentName;
		this.studentId = studentId;
	}

	public void displayStudent() {
		System.out.println("Student Name : " + studentName);
		System.out.println("Student ID : " + studentId);
		System.out.println(course.displayCourse());
	}
}
