package finance.bean.lifecycle.p10;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p10")
public class SpringConfig {

	@Bean
	//@Scope("prototype")
	public Employee employee() {
		return new Employee("PRD2001","Laptop");
	}
}
