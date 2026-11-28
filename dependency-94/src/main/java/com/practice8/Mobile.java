package com.practice8;

public class Mobile {
	String brand;
	String model;
	double price;

	Battery battery;

	public Mobile(String brand, String model, double price, Battery battery) {
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.battery = battery;
	}

	public void displayMobile() {
		System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);

        System.out.println(battery.displayBattery());
	}
}
