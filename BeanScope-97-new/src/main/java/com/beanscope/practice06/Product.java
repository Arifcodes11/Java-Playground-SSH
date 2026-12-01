package com.beanscope.practice06;

public class Product {
	private String productName;

	public Product(String productName) {
		this.productName = productName;
	}

	public void showProduct() {
		System.out.println("Product : " + productName);
	}
}
