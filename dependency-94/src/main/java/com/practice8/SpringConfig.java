package com.practice8;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
	@Bean
	public Battery battery() {
		return new Battery("Lithium Ion", 5000, 2);
	}

	@Bean
	public Mobile mobile() {
		return new Mobile("Samsung", "Galazy s series", 65000, battery());
	}
}
