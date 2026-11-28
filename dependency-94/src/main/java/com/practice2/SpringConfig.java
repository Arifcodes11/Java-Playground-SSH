package com.practice2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Engine engine() {
		return new Engine("Petrol", 120);
	}

	@Bean
	public Car car() {
		return new Car("Hyudai", "Creta", engine());
	}
}
