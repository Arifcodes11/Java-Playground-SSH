package finance.bean.lifecycle.p1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages="finance.bean.lifecycle.p1")
public class SpringConfig {
	@Bean
	@Scope("prototype")
	public Account account() {
		return new Account("23421345334","Kodewala");
	}
}
