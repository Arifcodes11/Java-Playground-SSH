package com.irctc.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.student.model.Appointment;

@Controller
public class AppointmentController {

	@PostMapping("bookAppointment")
	@ResponseBody
	public String bookAppointment(@ModelAttribute Appointment appointment) {

		System.out.println("Patient ID :"+appointment.getPatientId());
		System.out.println("Patient Name : " + appointment.getPatientName());
        System.out.println("Age : " + appointment.getAge());
        System.out.println("Disease : " + appointment.getDisease());
        System.out.println("Doctor Name : " + appointment.getDoctorName());
		return "Appointment booked successfully!";
	}
}
