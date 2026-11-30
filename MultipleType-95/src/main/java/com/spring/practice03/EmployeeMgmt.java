package com.spring.practice03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {
	@Autowired
	@Qualifier("EMP2")
	Employee employee;

	public void displayDetails() {
		System.out.println("EmployeeMgmt.displayDetails() START");

		employee.display();

		System.out.println("EmployeeMgm.displayDetails() END");
	}
}
