package com.practice19;

import org.springframework.beans.factory.annotation.Autowired;

public class Mobile {
	String brand;
	String model;
	double price;

	@Autowired
	Battery battery;

	public Mobile(String brand, String model, double price) {
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	public void displayMobile() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Price: " + price);
		System.out.println(battery.displayBattery());
	}
}
