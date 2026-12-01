package finance.bean.lifecycle.p6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p6")
public class SpringConfig {

	@Bean
	public Hospital hospital() {
		return new Hospital("Hos101", "Apollo");
	}
}
