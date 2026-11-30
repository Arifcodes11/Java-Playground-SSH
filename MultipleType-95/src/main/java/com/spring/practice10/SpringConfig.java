package com.spring.practice10;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice10")
public class SpringConfig {

	@Bean("EMP1")
	@Primary
	public Employee employee1() {
		return new Employee("Sheru");
	}
	@Bean
	public Employee employee2() {
		return new Employee("Arif");
	}
}
