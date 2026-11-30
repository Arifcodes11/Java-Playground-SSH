package com.spring.practice09;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {

	@Autowired
	Employee employee;

	public void displayDetails() {
		employee.display();
	}
}
