package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.student.model.Customer;

@Controller
public class CustomerRegistrationController {

	@PostMapping("registerCustomer")
	@ResponseBody
	public String registerCustomer(@ModelAttribute Customer customer) {
		System.out.println("Customer ID : " + customer.getCustomerId());
		System.out.println("Customer Name : " + customer.getCustomerName());
		System.out.println("Email : " + customer.getEmail());
		System.out.println("Phone : " + customer.getPhoneNumber());
		System.out.println("City : " + customer.getCity());

		return "Customer registerd successfully";
	}
}
