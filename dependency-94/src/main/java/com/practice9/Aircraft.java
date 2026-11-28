package com.practice9;

public class Aircraft {
	String aircraftName;
	String aircraftType;
	int seatingCapacity;

	public Aircraft(String aircraftName, String aircraftType, int seatingCapacity) {
		this.aircraftName = aircraftName;
		this.aircraftType = aircraftType;
		this.seatingCapacity = seatingCapacity;
	}

	public String displayAircraft() {
		return "Aircraf Name : " + aircraftName + "\nAircraft Type : " + aircraftType + "\nSeating Capacity : "
				+ seatingCapacity;
	}
}
