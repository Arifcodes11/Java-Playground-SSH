package com.spring.practice05;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {

	@Autowired
	@Qualifier("EMP1")
	Employee employee;

	public void displayDetails() {
		employee.display();
	}

}
