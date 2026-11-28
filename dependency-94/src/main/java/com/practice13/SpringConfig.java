package com.practice13;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Payment payment() {
		return new Payment("UPI", 2500, "TXN12345");
	}

	@Bean
	public Order order() {
		Order order = new Order(501, "Laptop");
		order.setPayment(payment());
		return order;
	}
}
