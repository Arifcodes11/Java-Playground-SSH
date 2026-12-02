package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ProductController {

	@GetMapping("product/{name}")
	@ResponseBody
	public String getProductDetails(@PathVariable("name") String productName) {
		System.out.println("Product Name : " + productName);
		return "Product details fetched successfully";
	}
}
