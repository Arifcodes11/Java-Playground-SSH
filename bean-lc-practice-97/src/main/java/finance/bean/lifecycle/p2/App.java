package finance.bean.lifecycle.p2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		ProductMgmt p1 = context.getBean(ProductMgmt.class);

		p1.showInfo();

		ProductMgmt p2 = context.getBean(ProductMgmt.class);
		
		p2.showInfo();
		
		context.close();
	}
}
