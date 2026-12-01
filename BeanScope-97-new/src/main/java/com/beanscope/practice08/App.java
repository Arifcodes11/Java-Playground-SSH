package com.beanscope.practice08;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(TicketConfig.class);
		
		for(int i = 1;i<=5;i++) {
			Ticket ticket = container.getBean(Ticket.class);
			
			ticket.showTicket();
		}
		System.out.println("Total Object created : "+Ticket.getCount());
	}
}
