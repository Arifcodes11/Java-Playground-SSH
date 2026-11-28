package com.practice20;

import org.springframework.beans.factory.annotation.Autowired;

public class BankAccount {

	String accountNumber;
	String accountType;
	double balance;

	@Autowired
	Customer customer;

	public BankAccount(String accountNumber, String accountType, double balance) {
		this.accountType = accountType;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public void displayBankAccount() {

		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Type: " + accountType);
		System.out.println("Balance: " + balance);
		System.out.println(customer.displayCustomer());
	}
}
