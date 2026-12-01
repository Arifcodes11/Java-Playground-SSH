package finance.bean.lifecycle.p2;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Product implements InitializingBean, DisposableBean {
	private String productName;
	private String name;

	public Product(String productName, String name) {
		super();
		System.out.println("1. Product(String productNumber, String name) Constructor....");

		this.productName = productName;
		this.name = name;

	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init...");
	}

	public void openProduct() {
		System.out.println("4. Using the bean --> Product.openProduct().. opening product record");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Product.afterPropertiesSet()");
	}

	@PreDestroy
	public void cleanup() {
		System.out.println(" 5. doing cleanup");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6. Product.destroy().....");
	}

}
