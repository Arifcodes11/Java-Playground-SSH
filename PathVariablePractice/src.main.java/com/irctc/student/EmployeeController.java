package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class EmployeeController {

	@GetMapping("employee/{id}")
	@ResponseBody
	public String getEmployeeDetails(@PathVariable("id") int employeeId) {

		System.out.println("Employee ID : " + employeeId);
		return "EmployeeDetails fetched successfully";
	}
}
