package com.practice18;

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
		return "Payment Mode : " + paymentMode + "\nAmount : " + amount + "\nTransaction Id : " + transactionId;
	}
}
