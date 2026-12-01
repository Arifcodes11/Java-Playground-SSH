package com.beanscope.practice10;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(AppConfig.class);
		
		for(int i =1;i<=5;i++) {
			Customer c = container.getBean(Customer.class);
			c.showCustomer();
		}
	}
}
