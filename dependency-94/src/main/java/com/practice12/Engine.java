package com.practice12;

public class Engine {
	String engineType;
	int horsePower;

	public Engine(String engineType, int horsePower) {
		this.engineType = engineType;
		this.horsePower = horsePower;
	}

	public String displayEngine() {
		return "Engine Type :" + engineType + "\nHorse Power : " + horsePower;
	}
}
