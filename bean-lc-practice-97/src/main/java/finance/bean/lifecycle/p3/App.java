package finance.bean.lifecycle.p3;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		StudentMgmt st1 = context.getBean(StudentMgmt.class);
		StudentMgmt st2 = context.getBean(StudentMgmt.class);

		st1.showInfo();
		st2.showInfo();
	}
}
