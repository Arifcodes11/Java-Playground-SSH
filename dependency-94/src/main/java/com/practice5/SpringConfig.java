package com.practice5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Processor processor() {
		return new Processor("Inten Core i7", 8, 3.5);
	}

	@Bean
	public Laptop laptop() {
		return new Laptop("Dell", 16, 512, processor());
	}
}
