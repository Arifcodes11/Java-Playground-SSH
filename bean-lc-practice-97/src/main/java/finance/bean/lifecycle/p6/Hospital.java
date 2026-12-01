package finance.bean.lifecycle.p6;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Hospital implements InitializingBean, DisposableBean {
	private String hospitalNumber;
	private String name;

	public Hospital(String hospitalNumber, String name) {
		super();
		System.out.println("1. Hospital(String hospitalNumber, String name) Constructor....");

		this.hospitalNumber = hospitalNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init");
	}

	public void openHospital() {
		System.out.println("4. Using the bean --> Hospital.openHospital().. opening hospital");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Hospital.afterPropertiesSet()....");
	}

	@PreDestroy
	public void cleanup() {
		System.out.println("5. doing cleaup");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6. Hospital.destroy().................");
	}

}
