package com.beanscope.practice04;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main(String[] args) {
    	ApplicationContext container =
                new AnnotationConfigApplicationContext(
                    BankConfig.class);
    	
    	BankAccount a1 = container.getBean(BankAccount.class);
    	BankAccount a2 = container.getBean(BankAccount.class);
    	
    	AccountService service =  container.getBean(AccountService.class);
    	
    	System.out.println("Before deposite");
    	a1.showBalance();
    	service.depositeMoney(a1);
    	System.out.println("After deposte using account2:");
    	a2.showBalance();
    	System.out.println(a1==a2);
	}
}
