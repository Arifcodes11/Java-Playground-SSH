package finance.bean.lifecycle.p7;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Vehicle implements InitializingBean, DisposableBean {
	private String vehicleNumber;
	private String name;

	public Vehicle(String vehicleNumber, String name) {
		super();

		System.out.println("1. Vehicle(String vehicleNumber, String name) Constructor....");
		this.vehicleNumber = vehicleNumber;
		this.name = name;
	}

	@PostConstruct
	public void init() {
		System.out.println("2. inside init...");
	}

	public void openVehicle() {
		System.out.println("4. Using the bean --> Vehicle.openVehicle().. opening vehicle");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. Vehicle.afterPropertiesSet()....");
	}

	@PreDestroy
	public void cleanup() {
		System.out.println("5. doing cleanup");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("6. Vehicle.destroy().................");
	}

}
