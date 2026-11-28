package com.practice10;

public class BankAccount {
	String accountNumber;
	String accountType;
	double balance;

	Customer customer;

	public BankAccount(String accountNumber, String accountType, double balance, Customer customer) {
		this.accountNumber = accountNumber;
		this.accountType = accountType;
		this.balance = balance;
		this.customer = customer;
	}

	public void displayBankAccount() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Type: " + accountType);
		System.out.println("Balance: " + balance);

		System.out.println(customer.displayCustomer());
	}
}
