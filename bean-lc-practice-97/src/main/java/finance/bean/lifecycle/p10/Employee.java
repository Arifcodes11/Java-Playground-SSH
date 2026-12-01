package finance.bean.lifecycle.p10;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee implements InitializingBean, DisposableBean {
	private String employeeNumber;
	private String name;

	public Employee(String employeeNumber, String name) {
		super();
		System.out.println("1. Employee(String employeeNumber, String name) Constructor....");
		this.employeeNumber = employeeNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init...");
	}

	public void openEmployee() {
		System.out.println("4. Using the bean --> Employee.openEmployee().. opening employee record");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Employee.afterPropertiesSet()");
	}

	@PreDestroy
	public void cleanup() {
		System.out.println("5. doing cleanup");
	}
	@Override
	public void destroy() throws Exception{
		System.out.println("6. Employee.destroy()....");
	}
}
