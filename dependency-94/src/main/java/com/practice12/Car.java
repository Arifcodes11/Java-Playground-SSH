package com.practice12;

public class Car {
	String carName;
	String model;
	Engine engine;

	public Car(String carName, String model) {
		this.carName = carName;
		this.model = model;

	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	public void displayCar() {
		System.out.println("Car Name : " + carName);
		System.out.println("Model : " + model);
		System.out.println(engine.displayEngine());
	}
}
