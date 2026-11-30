package com.spring.practice01;

public class EmployeeMgmt {

	Employee employee;

	public EmployeeMgmt(Employee employee) {
		this.employee = employee;
	}

	public void displayDetails() {
		employee.display();
	}
}
