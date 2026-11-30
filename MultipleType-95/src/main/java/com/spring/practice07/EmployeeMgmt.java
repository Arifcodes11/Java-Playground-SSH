package com.spring.practice07;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {

	@Autowired
	@Qualifier("EMP2")
	Employee employee;

	public void displayDetails() {
		employee.display();
	}
}
