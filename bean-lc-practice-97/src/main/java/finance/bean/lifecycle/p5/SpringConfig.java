package finance.bean.lifecycle.p5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p5")
public class SpringConfig {
	
	@Bean
	@Scope("singleton")
	public Bank bank() {
		return new Bank("BANK101","SBI");
	}
}
