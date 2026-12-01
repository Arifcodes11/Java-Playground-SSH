package com.beanscope.practice02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(EmployeeConfig.class);
		
		Employee emp1 = context.getBean(Employee.class);
		Employee emp2 = context.getBean(Employee.class);
		
		EmployeeService service = context.getBean(EmployeeService.class);
		
		service.display(emp1);
		service.display(emp2);
		
		System.out.println(emp1 == emp2);
	}
}
