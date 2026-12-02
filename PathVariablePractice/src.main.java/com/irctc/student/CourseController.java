package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CourseController {

	@GetMapping("course/{courseId}/{courseName}")
	@ResponseBody
	public String getCourseDetails(@PathVariable("courseId") int id, @PathVariable("courseName") String name) {
		System.out.println("Course ID : " + id);
		System.out.println("Course Name : " + name);
		return "Coursee details fetched successfully";
	}
}
