package com.beanscope.practice06;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container1 = new AnnotationConfigApplicationContext(ProductConfig.class);

		AnnotationConfigApplicationContext container2 = new AnnotationConfigApplicationContext(ProductConfig.class);

		Product p1 = container1.getBean(Product.class);
		Product p2 = container1.getBean(Product.class);

		Product p3 = container2.getBean(Product.class);

		System.out.println(p1 == p2);
		System.out.println(p1 == p3);

		container1.close();
		container2.close();

	}
}
