package com.beanscope.practice07;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(CourseConfig.class);

		Course java1 = container.getBean("javaCourse", Course.class);
		Course java2 = container.getBean("javaCourse", Course.class);

		Course spring1 = container.getBean("SpringCourse", Course.class);
		Course spring2 = container.getBean("SpringCourse", Course.class);

		java1.showCourse();
		spring1.showCourse();

		System.out.println(java1 == java2);
		System.out.println(spring1 == spring2);
	}
}
