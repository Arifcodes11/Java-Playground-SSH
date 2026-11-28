package com.practice14;

public class Hospital {
	String hospitalName;
	String location;
	int numberOfBeds;

	public Hospital(String hospitalName, String location, int numberOfBeds) {
		this.hospitalName = hospitalName;
		this.location = location;
		this.numberOfBeds = numberOfBeds;
	}

	public String displayHospital() {
		return "Hospital Name: " + hospitalName + "\nLocation: " + location + "\nNumber of Beds: " + numberOfBeds;
	}
}
