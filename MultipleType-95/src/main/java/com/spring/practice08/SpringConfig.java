package com.spring.practice08;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice08")
public class SpringConfig {

	@Bean("EMP1")
	public Employee employee1() {
		return new Employee("Arif");
	}

	@Bean("EMP2")
	@Primary
	public Employee employee2() {
		Employee e = new Employee("Sheru");
		return e;
	}
}
