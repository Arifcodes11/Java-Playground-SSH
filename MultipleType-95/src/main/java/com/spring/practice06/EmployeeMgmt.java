package com.spring.practice06;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {

	@Autowired
	@Qualifier("EMP3")
	Employee employee;
	
	public void displayDetails() {
		employee.display();
	}
}
