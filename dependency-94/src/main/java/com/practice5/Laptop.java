package com.practice5;

public class Laptop {
	String brand;
	int ram;
	int storage;

	Processor processor;

	public Laptop(String brand, int ram, int storage, Processor processor) {
		this.brand = brand;
		this.ram = ram;
		this.storage = storage;
		this.processor = processor;
	}

	public void displayLaptops() {
		System.out.println("Brand: " + brand);
		System.out.println("RAM: " + ram + " GB");
		System.out.println("Storage: " + storage + " GB");

		System.out.println(processor.displayProcessor());
	}
}
