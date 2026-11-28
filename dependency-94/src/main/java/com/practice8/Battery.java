package com.practice8;

public class Battery {
	String batteryType;
	int capacity;
	int warranty;

	public Battery(String batteryType, int capacity, int warranty) {
		this.batteryType = batteryType;
		this.capacity = capacity;
		this.warranty = warranty;
	}

	public String displayBattery() {
		return "Battery Type : " + batteryType + "\nCapacity : " + capacity + " mAh" + "\nWaranty : " + warranty
				+ " Years";
	}
}
