package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.student.model.Student;

@Controller
public class StudentRegistrationController {

	@PostMapping("registerStudent")
	@ResponseBody
	public String registerStudent(@ModelAttribute Student student) {

		System.out.println("Stduent ID : " + student.getStudentId());
		System.out.println("Student Name : " + student.getStudentName());
		System.out.println("Email : " + student.getEmail());
		System.out.println("Course : " + student.getCourse());

		return "Student registered successfully";
	}
}
