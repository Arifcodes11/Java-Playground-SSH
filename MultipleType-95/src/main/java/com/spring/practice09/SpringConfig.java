package com.spring.practice09;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice09")
public class SpringConfig {

	@Bean("EMP1")
	@Primary
	public Employee employee1() {
		Employee emp = new Employee("Sheru");
		return emp;
	}

	@Bean("EMP2")
	public Employee employee() {
		return new Employee("Arif");
	}
}
