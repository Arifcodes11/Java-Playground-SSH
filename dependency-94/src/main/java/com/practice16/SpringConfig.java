package com.practice16;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Course course() {
		return new Course("Java Full stack","6 month",3500);
	}
	@Bean
	public Student student() {
		return new Student("Rahul",101);
	}
}
