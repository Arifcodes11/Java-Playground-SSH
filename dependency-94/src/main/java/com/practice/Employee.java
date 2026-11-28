package com.practice;

public class Employee {
	String firstName;
	String lastName;
	String empCode;

	Address address;

	public Employee(String firstName, String lastName, String empCode, Address address) {

		this.firstName = firstName;
		this.lastName = lastName;
		this.empCode = empCode;
		this.address = address;
	}

	public void displayEmployee() {
		System.out.println("First Name: " + firstName);
		System.out.println("Last Name: " + lastName);
		System.out.println("Employee Code: " + empCode);

		System.out.println("Address: " + address.displayAddress());
	}

}
