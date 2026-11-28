package com.practice3;

public class Payment {
	String paymentMode;
	double amount;
	String transactionId;

	public Payment(String paymentMode, double amount, String transactionId) {
		this.paymentMode = paymentMode;
		this.amount = amount;
		this.transactionId = transactionId;
	}

	public String displayPayment() {
		return "Payment mode : " + paymentMode + "\nAmount : " + amount + "\nTransaction ID : " + transactionId;
	}
}
