package finance.bean.lifecycle.p4;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Loan implements InitializingBean, DisposableBean {
	private String loanNumber;
	private String name;

	public Loan(String loanNumber, String name) {
		super();

		System.out.println("1. Loan(String loanNumber, String name) Constructor....");

		this.loanNumber = loanNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init....");
	}

	public void openLoan() {
		System.out.println("4. Using the bean --> Loan.openLoan().. opening loan record");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Loan.afterPropertiesSet()...");
	}

	@PreDestroy
	public void cleanup() throws Exception {
		System.out.println("5. doing cleanup....");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6. Loan.destroy().....");
	}
}
