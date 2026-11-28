package com.practice15;

public class Department {
	String departmentName;
	int employeeCount;
	String departmentHead;
	
	public Department(String departmentName,int employeeCount,String departmentHead) {
		this.departmentName = departmentName;
        this.employeeCount = employeeCount;
        this.departmentHead = departmentHead;
	}
	public String displayDepartment() {

        return "Department: " + departmentName
                + "\nEmployee Count: " + employeeCount
                + "\nDepartment Head: " + departmentHead;
    }
}
