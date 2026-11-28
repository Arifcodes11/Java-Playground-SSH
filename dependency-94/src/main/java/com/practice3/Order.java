package com.practice3;

public class Order {
	int orderId;
	String productName;

	Payment payment;

	public Order(int orderId, String productName, Payment payment) {
		this.orderId = orderId;
		this.productName = productName;
		this.payment = payment;
	}

	public void displayOrder() {
		System.out.println("OrderID : " + orderId);
		System.out.println("Product : " + productName);

		System.out.println(payment.displayPayment());
	}
}
