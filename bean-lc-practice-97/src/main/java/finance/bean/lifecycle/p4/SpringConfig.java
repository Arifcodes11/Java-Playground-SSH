package finance.bean.lifecycle.p4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p4")
public class SpringConfig {

	@Bean
	public Loan loan() {
		return new Loan("LOAN4001", "Kiran");
	}
}
