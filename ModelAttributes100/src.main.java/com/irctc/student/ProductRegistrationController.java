package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.student.model.Product;

@Controller
public class ProductRegistrationController {

	@PostMapping("registerProduct")
	@ResponseBody
	public String registerProduct(@ModelAttribute Product product) {

		System.out.println("Product ID : " + product.getProductId());
		System.out.println("Product Name : " + product.getProductName());
		System.out.println("Price : " + product.getPrice());
		System.out.println("Quantity : " + product.getQuantity());

		return "Product registered succesfully";

	}
}
