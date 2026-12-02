package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderController {

	@GetMapping("order/{orderId}/{customerName}")
	@ResponseBody
	public String getOrderDetails(@PathVariable("orderId") int id, @PathVariable("customerName") String customer) {
		System.out.println("Order ID : " + id);
		System.out.println("Customer Name : " + customer);
		
		return "Order details fetched successfully";
	}
}
