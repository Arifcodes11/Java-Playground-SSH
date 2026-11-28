package com.practice13;

public class Order {
	int orderId;
	String productName;

	Payment payment;

	public Order(int orderId, String productName) {
		this.orderId = orderId;
		this.productName = productName;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public void displayOrder() {
		System.out.println("Order ID: " + orderId);
		System.out.println("Product: " + productName);
		System.out.println(payment.displayPayment());
	}
}
