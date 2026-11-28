package com.practice;

public class Address {
	String line1;
	String line2;
	String city;
	String state;
	String country;

	public Address(String line1, String line2, String city, String state, String country) {
		this.line1 = line1;
		this.line2 = line2;
		this.city = city;
		this.state = state;
		this.country = country;
	}

	public String displayAddress() {
		return line1 + ", " + line2 + ", " + city + ", " + state + ", " + country;
	}
}
