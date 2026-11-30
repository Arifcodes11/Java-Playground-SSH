package com.spring.practice02;

public class EmployeeMgmt {

	Employee employee;

	public EmployeeMgmt(Employee employee) {
		this.employee = employee;
	}

	public void displayDetails() {
		employee.display();
	}
}
