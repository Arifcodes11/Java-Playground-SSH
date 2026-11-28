package com.practice18;

import org.springframework.beans.factory.annotation.Autowired;

public class Order {
	int orderId;
	String productName;

	@Autowired
	Payment payment;

	public Order(int orderId, String productName) {
		this.orderId = orderId;
		this.productName = productName;
	}

	public void displayOrder() {
		System.out.println("Order ID : " + orderId);
		System.out.println("Product : " + productName);
		System.out.println(payment.displayPayment());
	}
}
