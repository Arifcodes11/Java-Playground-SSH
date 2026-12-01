package finance.bean.lifecycle.p7;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p7;")
public class SpringConfig {
	@Bean
	public Vehicle vehicle() {
		return new Vehicle("KA144563", "Dio");
	}
}
