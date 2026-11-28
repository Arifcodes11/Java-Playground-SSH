package com.practice1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Course course() {
		return new Course("JavaFullStack", "6 months", 35000);
	}

	@Bean
	public Student student() {
		return new Student("Rahul", 101, course());
	}
}
