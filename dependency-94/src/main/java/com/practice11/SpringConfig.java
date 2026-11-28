package com.practice11;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Course course() {
		return new Course("Java Full Stack", "6 Months", 35000);
	}

	@Bean
	public Student student() {
		Student student = new Student("Rahul", 101);
		student.setCourse(course());
		return student;
	}
}
