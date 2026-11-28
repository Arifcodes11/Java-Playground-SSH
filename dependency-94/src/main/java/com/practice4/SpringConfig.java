package com.practice4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public Hospital hospital() {
		return new Hospital("Appllo", "Ban", 500);
	}

	@Bean
	public Doctor doctor() {
		return new Doctor("Dr. Arjun", "Cardiologist", hospital());
	}
}
