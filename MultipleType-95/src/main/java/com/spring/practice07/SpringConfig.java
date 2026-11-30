
package com.spring.practice07;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.spring.practice07")
public class SpringConfig {

	@Bean("EMP1")
	@Primary
	public Employee employee1() {
		return new Employee("Arif");
	}
	@Bean("EMP2")
	public Employee employee2() {
		return new Employee("Sheru");
	}
}
