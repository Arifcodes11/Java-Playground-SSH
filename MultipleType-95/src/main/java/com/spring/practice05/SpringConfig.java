package com.spring.practice05;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice05")
public class SpringConfig {
	
	@Bean("EMP1")
	public Employee employee1() {
		Employee emp = new Employee("Rahul");
		return emp;
	}
	@Bean("EMP2")
	@Primary
	public Employee employee2() {
		Employee emp = new Employee("Virat");
		return emp;
	}
}
