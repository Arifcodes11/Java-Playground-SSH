package com.beanscope.practice10;

import org.springframework.stereotype.Component;

@Component
public class CustomerService {

	public void display(Customer customer) {
		customer.showCustomer();
	}
}
