package com.practice9;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Aircraft aircraft() {
		return new Aircraft("Airbus A320", "Commercial", 180);
	}

	@Bean
	public Flight flight() {
		return new Flight("AI202", "Bengaluru", "Delhi", aircraft());
	}
}
