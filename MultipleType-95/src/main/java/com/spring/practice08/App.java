package com.spring.practice08;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		EmployeeMgmt e = context.getBean(EmployeeMgmt.class);

		e.displayDetails();
	}
}
