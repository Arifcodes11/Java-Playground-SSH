package finance.bean.lifecycle.p2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p2")
public class SpringConfig {

	@Bean
	public Product product() {
		return new Product("PRD2001", "Laptop");
	}
}
