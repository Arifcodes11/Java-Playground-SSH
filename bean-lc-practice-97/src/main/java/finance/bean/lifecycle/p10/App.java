package finance.bean.lifecycle.p10;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		EmployeeMgmt emp1 = context.getBean(EmployeeMgmt.class);

		emp1.showInfo();

		EmployeeMgmt emp2 = context.getBean(EmployeeMgmt.class);

		emp2.showInfo();
		
		context.close();
	}
}
