package com.practice7;

public class Company {
	String companyName;
	String companyLocation;

	Department department;

	public Company(String companyName, String companyLocation, Department department) {
		this.companyName = companyName;
		this.companyLocation = companyLocation;
		this.department = department;
	}

	public void displayCompany() {
		System.out.println("Company Name : " + companyName);
		System.out.println("Company Location : " + companyLocation);
		System.out.println(department.displayDepartment());
	}
}
