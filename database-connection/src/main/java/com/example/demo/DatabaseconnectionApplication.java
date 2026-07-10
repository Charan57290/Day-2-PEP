package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DatabaseconnectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(DatabaseconnectionApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(UserRepository repository) {
		return (args) -> {
			if (repository.count() == 0) {
				User defaultUser = new User();
				defaultUser.setUsername("admin");
				defaultUser.setPassword("Admin@123");
				repository.save(defaultUser);
			}
		};
	}
}