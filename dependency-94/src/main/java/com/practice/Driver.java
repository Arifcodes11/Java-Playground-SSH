package com.practice;

public class Driver {
	public static void main(String[] args) {
		Address address = new Address("27th Main", "16th Cross", "Bangalore", "Karnataka", "India");
		Employee employee = new Employee("Rahul", "Sharma", "EMP101", address);

		employee.displayEmployee();
	}
}
