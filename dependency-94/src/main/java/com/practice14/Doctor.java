package com.practice14;

public class Doctor {
	String doctorName;
	String specialization;

	Hospital hospital;

	public Doctor(String doctorName, String specialization) {
		this.doctorName = doctorName;
		this.specialization = specialization;
	}

	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}

	public void displayDoctor() {

		System.out.println("Doctor Name: " + doctorName);
		System.out.println("Specialization: " + specialization);
		System.out.println(hospital.displayHospital());
	}
}
