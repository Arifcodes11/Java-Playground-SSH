package finance.bean.lifecycle.p5;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Bank implements InitializingBean, DisposableBean {
	private String bankNumber;
	private String name;

	public Bank(String bankNumber, String name) {
		super();
		System.out.println("1. Bank(String bankNumber, String name) Constructor....");

		this.bankNumber = bankNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init...");
	}

	public void openBank() {
		System.out.println("4. Using the bean --> Bank.openBank().. opening bank");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Bank.afterPropertiesSet()....");
	}

	@PreDestroy
	public void cleanup() {
		System.out.println("5. doing cleanup");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6. Bank.destroy().................");
	}
}
