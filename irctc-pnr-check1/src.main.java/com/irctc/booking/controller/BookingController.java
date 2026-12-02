package com.irctc.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.booking.model.Booking;

@Controller
public class BookingController {

	@PostMapping("bookTicket")
	@ResponseBody
	public String bookTicker(@ModelAttribute Booking booking) { // PAth variable or request Param but now model

		System.out.println("From : " + booking.getFrom());
		System.out.println("To : " + booking.getTo());
		System.out.println("Pax Name : " + booking.getPaxName());
		System.out.println("Date of booking : " + booking.getDob());
		System.out.println("Train Name : " + booking.getTrainName());// attribute
		return "Your ticker has been book successfully";
	}
}
