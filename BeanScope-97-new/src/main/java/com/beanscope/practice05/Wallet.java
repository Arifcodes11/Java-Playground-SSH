package com.beanscope.practice05;

public class Wallet {
	private double balance = 500;

	public void addMoney(double amount) {
		balance = balance + amount;
	}

	public void showBalance() {
		System.out.println("Wallet Balance : " + balance);
	}
}
