package com.beanscope.practice04;

public class BankAccount {
	private double balance = 1000;

	public void deposite(double amount) {
		balance = balance + amount;
	}
	public void showBalance() {
		System.out.println("Balance : "+balance);
	}
}
