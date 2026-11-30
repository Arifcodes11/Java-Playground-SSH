package com.spring.practice02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		EmployeeMgmt employee = context.getBean("employeeMgmt",EmployeeMgmt.class);
		
		employee.displayDetails();
	}
}
