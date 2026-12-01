package finance.bean.lifecycle.p5;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
		BankMgmt bm1 = context.getBean(BankMgmt.class);
		BankMgmt bm2 = context.getBean(BankMgmt.class);

		bm1.showInfo();
		bm2.showInfo();

		context.close();
	}
}
