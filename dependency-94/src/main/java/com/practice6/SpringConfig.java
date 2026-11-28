package com.practice6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

	@Bean
	public BookShelf bookShelf() {
		return new BookShelf(10, 500, "Wood");
	}

	@Bean
	public Library library() {
		return new Library("Central Library", "Bangalore", bookShelf());
	}
}
