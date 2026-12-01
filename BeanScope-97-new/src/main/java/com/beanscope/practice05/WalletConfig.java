package com.beanscope.practice05;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class WalletConfig {

	@Bean
	//@Scope("prototype")
	public Wallet wallet() {
		return new Wallet();
	}

	@Bean
	public WalletService walletService() {
		return new WalletService();
	}
}