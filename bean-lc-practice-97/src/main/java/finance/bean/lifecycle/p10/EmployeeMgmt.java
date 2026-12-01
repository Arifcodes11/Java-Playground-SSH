package finance.bean.lifecycle.p10;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMgmt {//single

	@Autowired
	Employee employee;//prototype
	
	public void showInfo() {
		System.out.println("EMployeeMgmt.showInfp");
		employee.openEmployee();
	}
}
