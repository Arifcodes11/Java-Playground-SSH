package finance.bean.lifecycle.p3;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Student implements InitializingBean, DisposableBean {
	private String studentNumber;
	private String name;

	public Student(String studentNumber, String name) {
		System.out.println("1. Student(String studentNumber, String name) Constructor....");

		this.studentNumber = studentNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init...");
	}

	public void openStudent() {
		System.out.println("4. Using the bean --> Student.openStudent().. opening student record");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Student.afterPropertiesSet()");
	}

	@PreDestroy
	public void cleanuo() {
		System.out.println("5. doing cleanip");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6 .Student.destroy()......");
	}
}
