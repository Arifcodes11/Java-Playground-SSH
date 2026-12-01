package com.beanscope.practice06;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductConfig {
	
	@Bean
	public Product product() {
		return new Product("Laptop");
	}
	@Bean
	public ProductService productService() {
		return new  ProductService();
	}
}
