package com.beanscope.practice10;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Customer {
	private static int count = 0;
	
	private int customerId;
	private String customerName;
	
	public Customer() {
		count++;
		customerId = count;
		customerName = "Customer"+customerId;
	}
	 public void showCustomer() {
	        System.out.println("Customer ID: " + customerId);
	        System.out.println("Customer Name: " + customerName);
	    }
}
