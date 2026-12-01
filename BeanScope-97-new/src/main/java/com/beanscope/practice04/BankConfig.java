package com.beanscope.practice04;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankConfig {
	@Bean
	public BankAccount bankAccount() {
		return new BankAccount();
	}

	@Bean
	public AccountService accountService() {
		return new AccountService();
	}
}
