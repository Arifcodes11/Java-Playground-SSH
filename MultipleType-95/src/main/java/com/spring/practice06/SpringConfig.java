package com.spring.practice06;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice06")
public class SpringConfig {
	
	@Bean("EMP1")
	public Employee emp1() {
		return new Employee("Arif");
	}
	@Bean("EMP2")
	@Primary
	public Employee emp2() {
		return new Employee("Rahul");
	}
	@Bean("EMP3")
	public Employee emp3() {
		return new Employee("Deepak");
	}
}

