package com.practice17;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {
	String carName;
	String model;

	@Autowired
	Engine engine;

	public Car() {

	}

	public Car(String carName, String model) {
		this.carName = carName;
		this.model = model;
	}

	public void displayCar() {

		System.out.println("Car Name: " + carName);
		System.out.println("Model: " + model);
		System.out.println(engine.displayEngine());
	}

}
