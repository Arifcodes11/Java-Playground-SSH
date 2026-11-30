package com.spring.practice01;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Employee employee() {
		return new Employee("Arif", "A");
	}

	@Bean
	public EmployeeMgmt employeeMgmt(Employee employee) {
		return new EmployeeMgmt(employee);
	}
}
