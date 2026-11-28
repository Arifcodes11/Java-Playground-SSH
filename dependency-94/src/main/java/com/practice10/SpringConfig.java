package com.practice10;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Customer customer() {
		return new Customer(101, "Rahul Sharma", "987654322");
	}

	@Bean
    public BankAccount bankAccount() {

        return new BankAccount(
                "SB10001",
                "Savings",
                50000,
                customer()
        );
    }
}
