package com.beanscope.practice07;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class CourseConfig {

	@Bean("javaCourse")
	public Course course() {
		return new Course("Java Backend");
	}
	@Bean("SpringCourse")
	@Scope("prototype")
	public Course springCourse() {
		return new Course("Spring FrameWork");
	}
	
	@Bean
	public CourseService courseService() {
		return new CourseService();
	}
}
