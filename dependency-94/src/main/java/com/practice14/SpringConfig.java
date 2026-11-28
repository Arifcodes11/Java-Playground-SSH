package com.practice14;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Hospital hospital() {
		return new Hospital("Apollo", "Ben", 500);
	}

	@Bean
	public Doctor doctor() {
		Doctor doctor = new Doctor("Dr.Arjun", "Cardiologist");

		doctor.setHospital(hospital());

		return doctor;
	}
}
