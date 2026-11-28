package com.practice3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Payment payment() {
		return new Payment("UPI", 2500, "TXN1234");
	}

	@Bean
	public Order order() {
		return new Order(501, "Laptop", payment());
	}
}
