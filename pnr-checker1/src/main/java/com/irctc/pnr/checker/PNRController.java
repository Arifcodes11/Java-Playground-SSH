package com.irctc.pnr.checker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PNRController {
	@GetMapping("/checkPNR")//action Name
	@ResponseBody
	public String checkPNR() {
		System.out.println("PNRController.checkPNR()!!!!!!!!!!!!!!");
		return "hii";
	}
	@GetMapping("/validateCaptcha") // action name
	@ResponseBody
	public String captcha() {
		System.out.println("PNRController.captcha()!!!!!!!!!!!!!!!!!!!!!!!!!!!1");
		return "captcha validation done";
	}
}
