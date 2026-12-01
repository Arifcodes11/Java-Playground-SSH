package com.beanscope.practice02;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class EmployeeConfig {

	@Bean
	@Scope("prototype")
	public Employee employee() {
		return new Employee(101, "Arun");
	}

	@Bean
	public EmployeeService employeeService() {
		return new EmployeeService();
	}
}
