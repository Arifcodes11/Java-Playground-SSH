package com.beanscope.practice03;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(StudentConfig.class);

		Student st1 = context.getBean(Student.class);
		Student st2 = context.getBean(Student.class);

		StudentService service = context.getBean(StudentService.class);

		service.display(st1);
		service.display(st2);

		System.out.println(st1 == st2);
	}
}
