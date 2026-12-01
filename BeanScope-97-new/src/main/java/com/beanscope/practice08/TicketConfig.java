package com.beanscope.practice08;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class TicketConfig {

	@Bean
	@Scope("prototype")
	public Ticket ticket() {
		return new Ticket();
	}

	@Bean
	public TicketService ticketService() {
		return new TicketService();
	}
}
