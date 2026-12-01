package com.beanscope.practice09;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(DepartmentConfig.class);

		Department dep1 = container.getBean(Department.class);
		Department dep2 = container.getBean(Department.class);
		DepartmentService service = container.getBean(DepartmentService.class);
		service.display(dep1);
		
		System.out.println(dep1 == dep2);
	}
}
