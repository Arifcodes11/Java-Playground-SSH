package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.student.model.Employee;

@Controller
public class EmployeeRegistrationController {

	@PostMapping("registerEmployee")
	@ResponseBody
	public String registerEmployee(@ModelAttribute Employee employee) {

		System.out.println("Employee ID : " + employee.getEmployeeId());
		System.out.println("Employee Name : " + employee.getEmployeeName());
		System.out.println("Department : " + employee.getDepartment());
		System.out.println("Salary : " + employee.getSalary());
		
		return "Employee regitsetered succesfully";
	}
}
