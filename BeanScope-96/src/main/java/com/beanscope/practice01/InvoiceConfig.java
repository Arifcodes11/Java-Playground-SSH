package com.beanscope.practice01;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InvoiceConfig {

	@Bean
	public Invoice invoice() {
		return new Invoice("INV101", "Rahul");
	}

	@Bean
	public InvoiceService invoiceService() {
		return new InvoiceService();
	}
}
