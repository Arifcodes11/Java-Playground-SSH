package com.practice20;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
		BankAccount bankAccount = context.getBean(BankAccount.class);
		bankAccount.displayBankAccount();
	}
}
