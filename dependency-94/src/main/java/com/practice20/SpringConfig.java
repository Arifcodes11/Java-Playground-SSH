package com.practice20;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Customer customer() {
		return new Customer(101, "Rahul Sharma", "98765432");
	}

	@Bean
	public BankAccount bankAccount() {
		return new BankAccount("SBI1011", "Saving", 50000);
	}
}
