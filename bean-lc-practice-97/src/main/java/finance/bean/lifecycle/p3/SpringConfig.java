package finance.bean.lifecycle.p3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "finance.bean.lifecycle.p3")
public class SpringConfig {

	@Bean
	public Student student() {
		Student student = new Student("STU123", "Anita");
		return student;
	}
}
