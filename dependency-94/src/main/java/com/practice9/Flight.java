package com.practice9;

public class Flight {
	String flightNumber;
	String source;
	String destination;

	Aircraft aircraft;

	public Flight(String flightNumber, String source, String destination, Aircraft aircraft) {
		this.flightNumber = flightNumber;
		this.source = source;
		this.destination = destination;
		this.aircraft = aircraft;
	}

	public void displayFlight() {
		System.out.println("Flight Number: " + flightNumber);
		System.out.println("Source: " + source);
		System.out.println("Destination: " + destination);

		System.out.println(aircraft.displayAircraft());
	}
}
