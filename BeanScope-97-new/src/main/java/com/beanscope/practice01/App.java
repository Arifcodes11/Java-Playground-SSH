package com.beanscope.practice01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(InvoiceConfig.class);
		
		Invoice in1 = context.getBean(Invoice.class);
		Invoice in2 = context.getBean(Invoice.class);
		
		InvoiceService service = context.getBean(InvoiceService.class);
		
		service.display(in1);
		service.display(in2);
		
		System.out.println(in1 == in2);
	}
}
