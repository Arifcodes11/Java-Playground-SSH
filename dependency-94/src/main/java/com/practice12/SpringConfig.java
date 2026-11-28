package com.practice12;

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
		Car car = new Car("Hyundai", "creta");
		car.setEngine(engine());
		return car;
	}
}
