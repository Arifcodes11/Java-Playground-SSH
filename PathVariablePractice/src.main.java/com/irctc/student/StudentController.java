
package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class StudentController {

    // Handler method to handle the request

    @GetMapping("student/{id}")
    @ResponseBody
    public String getStudentDetails(
            @PathVariable("id") String studentId) {

        System.out.println(
            "Check student details for ID: " + studentId
        );

        return "Student details fetched successfully";
    }
}
