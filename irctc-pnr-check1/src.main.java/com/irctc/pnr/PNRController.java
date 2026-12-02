package com.irctc.pnr;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PNRController {

	/*
	 * @GetMapping("pnrStatus")
	 * 
	 * @ResponseBody // Handler Methods which will handle / take care of your
	 * request public String checkPNRStatus(@RequestParam("pnr")String pnrNumber) {
	 * return "B1-23"; }
	 */

	@GetMapping("pnrStatus/{pnr}")
	@ResponseBody
	// Handler Methods which will handle / take care of your request
	public String checkPNRStatus(@PathVariable("pnr") String pnrNumber) {

		System.out.println("Check pnr status for the : " + pnrNumber);
		return "B1-23";
	}
}
