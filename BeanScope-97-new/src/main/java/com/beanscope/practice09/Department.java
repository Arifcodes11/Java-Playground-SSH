package com.beanscope.practice09;

import org.springframework.stereotype.Component;

@Component
public class Department {
	private String departmentName = "Development";
	public void showDepartment() {
		System.out.println("Department : "+departmentName);
	}
}
