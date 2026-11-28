package com.practice2;

public class Car {

	String carName;
	String model;

	Engine engine;

	public Car(String carName, String model, Engine engine) {
		this.carName = carName;
		this.model = model;
		this.engine = engine;
	}

	public void displayCar() {
		System.out.println("Car name : " + carName);
		System.out.println("Model : " + model);

		System.out.println(engine.displayEngine());
	}
}
