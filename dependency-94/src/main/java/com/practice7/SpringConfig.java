package com.practice7;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Department department() {
		return new Department("IT", 50, "Rahul");
	}

	@Bean
	public Company company() {
		return new Company("Infosys", "Bengaluru", department());
	}
}
