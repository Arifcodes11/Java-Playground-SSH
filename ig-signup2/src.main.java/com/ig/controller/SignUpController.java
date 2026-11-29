package com.ig.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SignUpController {

	@PostMapping("signup")

	@ResponseBody

	public String doSignUp() {

		return "SignUp Completed";
	}
}
