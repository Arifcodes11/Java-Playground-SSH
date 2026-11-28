package com.practice15;

public class Company {
	String companyName;
	String companyLocation;

	Department department;

	public Company(String companyName, String companyLocation) {
		this.companyName = companyName;
		this.companyLocation = companyLocation;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public void displayCompany() {
		System.out.println("Company: " + companyName);
		System.out.println("Location: " + companyLocation);
		System.out.println(department.displayDepartment());

	}
}
