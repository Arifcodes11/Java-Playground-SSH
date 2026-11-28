package com.practice10;

public class Customer {
	int customerId;
	String customerName;
	String phoneNumber;

	public Customer(int customerId, String customerName, String phoneNumber) {
		this.customerId = customerId;
		this.customerName = customerName;
		this.phoneNumber = phoneNumber;
	}

	public String displayCustomer() {
		return "Customer ID : " + customerId + "\nCustomer Name : " + customerName + "\nPhoneNumber : " + phoneNumber;
	}
}
