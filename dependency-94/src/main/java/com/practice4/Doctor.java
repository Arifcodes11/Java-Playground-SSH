package com.practice4;

public class Doctor {

	String doctorName;
	String specialization;

	Hospital hospital;

	public Doctor(String doctorName, String specialization, Hospital hospital) {
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.hospital = hospital;
	}

	public void displayMessage() {
		System.out.println("Doctor Name: " + doctorName);
		System.out.println("Specialization: " + specialization);

		System.out.println(hospital.displayHospital());
	}
}
