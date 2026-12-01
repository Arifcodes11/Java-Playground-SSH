package finance.bean.lifecycle.p6;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		HospitalMgmt h1 = context.getBean(HospitalMgmt.class);
		HospitalMgmt h2 = context.getBean(HospitalMgmt.class);

		h1.showInfo();
		h2.showInfo();

		context.close();
	}
}
