package finance.bean.lifecycle.p4;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		LoanMgmt l1 = context.getBean(LoanMgmt.class);
		LoanMgmt l2 = context.getBean(LoanMgmt.class);

		l1.showInfo();
		l2.showInfo();

		//context.close();
	}
}
