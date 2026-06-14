package it.uniroma3.tornei_calcio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication(scanBasePackages = {"it.uniroma3.tornei_calcio", "it.authentication"})
public class TorneiCalcioApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(TorneiCalcioApplication.class, args);
	}
	
}
