package com.beanscope.practice01;

public class Invoice {
	private String invoiceId;
	private String customerName;

	public Invoice(String invoiceId, String customerName) {
		this.invoiceId = invoiceId;
		this.customerName = customerName;
	}

	public void showInvoice() {
		System.out.println("Invoice ID : " + invoiceId);
		System.out.println("Customer : " + customerName);
	}
}
