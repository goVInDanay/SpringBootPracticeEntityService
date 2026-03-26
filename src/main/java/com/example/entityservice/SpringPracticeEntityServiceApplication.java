package com.example.entityservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SpringPracticeEntityServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringPracticeEntityServiceApplication.class, args);
	}

}
