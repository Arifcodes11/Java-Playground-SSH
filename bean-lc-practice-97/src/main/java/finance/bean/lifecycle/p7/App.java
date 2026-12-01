package finance.bean.lifecycle.p7;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

		VehicleMgmt v1 = context.getBean(VehicleMgmt.class);
		VehicleMgmt v2 = context.getBean(VehicleMgmt.class);

		v1.showInfo();
		v2.showInfo();

		context.close();
	}
}
