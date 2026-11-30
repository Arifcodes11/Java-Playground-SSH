package com.spring.practice04;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice04")
public class SpringConfig {
	@Bean("EMP1")
	public Employee employee1() {
		Employee emp = new Employee("John");

		return emp;
	}

	@Bean("EMP2")
	@Primary
	public Employee employee2() {
		Employee emp = new Employee("Arif");
		return emp;
	}
}
