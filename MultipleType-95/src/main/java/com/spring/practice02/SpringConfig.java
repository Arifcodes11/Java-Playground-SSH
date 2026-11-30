package com.spring.practice02;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean("EMP1")
	public Employee employee1() {
		return new Employee("Arif", "A");
	}

	@Bean("EMP2")
	public Employee employee2() {
		return new Employee("Rahul", "G");
	}

	@Bean
	public EmployeeMgmt employeeMgmt(Employee employee) {
		return new EmployeeMgmt(employee);
	}
}
