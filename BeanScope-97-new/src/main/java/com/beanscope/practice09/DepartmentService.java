package com.beanscope.practice09;

import org.springframework.stereotype.Component;

@Component
public class DepartmentService {

	public void display(Department department) {
		department.showDepartment();
	}
}
