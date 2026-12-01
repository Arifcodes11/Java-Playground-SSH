package finance.bean.lifecycle.p1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		AccountMgmt accountMgmt = context.getBean(AccountMgmt.class);

		accountMgmt.showInfo();

		AccountMgmt accountMgmt1 = context.getBean(AccountMgmt.class);

		accountMgmt1.showInfo();
		
		
		System.out.println(accountMgmt==accountMgmt1);
	}
}
