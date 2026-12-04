package com.zepto.orders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.zepto.orders.response.OrderStatusResponse;
import com.zepto.orders.service.OrderService;

@Controller
public class OrderController {

	@Autowired
	OrderService orderService;

	/*
	 * @GetMapping("orderStatus") // @ResponseBody public String
	 * orderStatus(@RequestParam("orderID") String orderId, Model model) {
	 * System.out.println(" Received request for order : " + orderId);
	 * 
	 * OrderStatusResponse orderStatusResponse =
	 * orderService.getOrderStatus(orderId);
	 * 
	 * OrderStatusResponse orderStatusResponse = new OrderStatusResponse();
	 * orderStatusResponse.setMessage("Your order has been delivered");
	 * orderStatusResponse.setOrderId(orderId);
	 * orderStatusResponse.setOrderNumber(orderId);
	 * orderStatusResponse.setOrderStatus("Delivered");
	 * orderStatusResponse.setPaymentStatus("PAID");
	 * 
	 * 
	 * //learning purpose only..... model.addAttribute("orderResponse",
	 * orderStatusResponse);
	 * 
	 * return "order-status"; // --> /WEB-INF/views/order-status.jsp }
	 */
	@GetMapping("orderStatus")
	public ModelAndView orderStatus(@RequestParam("orderID") String orderId) {
		System.out.println(" Received request for order : " + orderId);

		OrderStatusResponse orderStatusResponse = orderService.getOrderStatus(orderId);

		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("order-status");
		//model will only carry data... view+data combine then Model and VEIWW
		modelAndView.addObject("orderResponse", orderStatusResponse);

		return modelAndView; // --> /WEB-INF/views/order-status.jsp
		
		
		//sending data and view together......
	}


}
