package pjatk.sri02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class Sri02Application {

	public static void main(String[] args) {
		SpringApplication.run(Sri02Application.class, args);
	}

}
