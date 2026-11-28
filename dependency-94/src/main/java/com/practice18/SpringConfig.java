package com.practice18;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Payment payment() {
		return new Payment("UPI",2500,"TXN12345");
	}
	@Bean
	public Order order() {
		return new Order(501,"Laptop");
	}
}
