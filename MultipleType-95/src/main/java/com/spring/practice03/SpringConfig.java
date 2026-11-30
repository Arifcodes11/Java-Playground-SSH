package com.spring.practice03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice03")
public class SpringConfig {
	@Bean("EMP1")
	@Primary
	public Employee employee1() {
		Employee emp = new Employee("Kodewala", "Acadamy");
		return emp;
	}

	@Bean("EMP2")
	public Employee employee2() {
		Employee emp = new Employee("New Kodewala", "New Academy");
		return emp;
	}
}
