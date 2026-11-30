package com.spring.practice01;

public class Employee {
	String firstName;
	String lastName;

	public Employee(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public void display() {
		System.out.println(firstName);
		System.out.println(lastName);
	}
}
